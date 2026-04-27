package com.ElOuedUniv.maktaba.data.repository

import android.util.Log
import com.ElOuedUniv.maktaba.data.di.SupabaseProvider
import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.exception.PostgrestRestException
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.UUID
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabaseProvider: SupabaseProvider
) : BookRepository {

    private val supabaseClient get() = supabaseProvider.client

    companion object {
        private const val TAG = "SupabaseBookRepo"
        private const val DEFAULT_AUTHOR = "Unknown Author"
        private val json = Json {
            encodeDefaults = true
            explicitNulls = false
            ignoreUnknownKeys = true
        }
    }

    override fun getAllBooks(): Flow<List<Book>> = flow {
        if (supabaseClient == null) {
            Log.w(TAG, "Supabase is not configured. Returning an empty book list.")
            emit(emptyList())
            return@flow
        }
        emit(fetchBooks())
    }

    override suspend fun getBookByIsbn(isbn: String): Book? {
        if (supabaseClient == null) {
            Log.w(TAG, "Supabase is not configured. Book details are unavailable.")
            return null
        }
        return fetchBooks().firstOrNull { it.isbn == isbn }
    }

    override suspend fun addBook(
        book: Book,
        coverImageBytes: ByteArray?,
        coverImageExtension: String?
    ) {
        if (supabaseClient == null) {
            Log.e(TAG, "Supabase is not configured. Add book is unavailable.")
            throw BookPersistenceException(
                message = "Remote book sync is unavailable. Add SUPABASE_URL and SUPABASE_ANON_KEY to local.properties."
            )
        }
        runCatching {
            val imageUrl = uploadCoverIfNeeded(coverImageBytes, coverImageExtension)
            val insertPayload = SupabaseBookInsertPayload(
                title = book.title,
                author = DEFAULT_AUTHOR,
                isbn = book.isbn,
                pages = book.nbPages,
                imageUrl = imageUrl ?: book.imageUrl
            )

            Log.d(TAG, "Insert payload: ${json.encodeToString(insertPayload)}")

            val response = supabaseClient!!.postgrest["books"].insert(insertPayload) {
                select()
            }

            Log.d(TAG, "Insert response body: ${response.data}")
        }.getOrElse { throwable ->
            val errorMessage = buildSupabaseErrorMessage(
                prefix = "Failed to save the book to Supabase.",
                throwable = throwable
            )
            Log.e(TAG, errorMessage, throwable)
            throw BookPersistenceException(
                message = errorMessage,
                cause = throwable
            )
        }
    }

    private suspend fun fetchBooks(): List<Book> {
        val rows = runCatching {
            val response = supabaseClient!!.postgrest["books"]
                .select(
                    Columns.list(
                        "id",
                        "title",
                        "author",
                        "isbn",
                        "pages",
                        "imageUrl",
                        "created_at"
                    )
                )
            Log.d(TAG, "Fetch response body: ${response.data}")
            response.decodeList<SupabaseBookRow>()
        }.getOrElse { throwable ->
            val errorMessage = buildSupabaseErrorMessage(
                prefix = "Failed to fetch books from Supabase.",
                throwable = throwable
            )
            Log.e(TAG, errorMessage, throwable)
            throw BookPersistenceException(
                message = errorMessage,
                cause = throwable
            )
        }

        Log.d(TAG, "Fetched ${rows.size} rows from Supabase.")

        val mappedBooks = rows.mapNotNull { row ->
            val isbn = row.isbn?.trim().orEmpty()
            val title = row.title?.trim().orEmpty()
            val pages = row.pages

            if (isbn.isBlank() || title.isBlank() || pages == null) {
                null
            } else {
                Book(
                    id = row.id,
                    isbn = isbn,
                    title = title,
                    nbPages = pages,
                    imageUrl = row.imageUrl?.takeIf { it.isNotBlank() }
                )
            }
        }

        Log.d(TAG, "Mapped ${mappedBooks.size} books for UI.")
        return mappedBooks
    }

    private suspend fun uploadCoverIfNeeded(
        coverImageBytes: ByteArray?,
        coverImageExtension: String?
    ): String? {
        if (coverImageBytes == null || coverImageExtension.isNullOrBlank()) {
            return null
        }

        val filePath = "covers/${UUID.randomUUID()}.${coverImageExtension.lowercase()}"
        Log.d(TAG, "Uploading cover to bucket 'book_covers' at path '$filePath'")
        return runCatching {
            val bucket = supabaseClient!!.storage.from("book_covers")
            bucket.upload(filePath, coverImageBytes)
            val publicUrl = bucket.publicUrl(filePath)
            Log.d(TAG, "Cover upload succeeded. Public URL: $publicUrl")
            publicUrl
        }.getOrElse { throwable ->
            val errorMessage = buildSupabaseErrorMessage(
                prefix = "Failed to upload the cover image to the 'book_covers' bucket.",
                throwable = throwable
            )
            Log.e(TAG, errorMessage, throwable)
            throw BookPersistenceException(
                message = errorMessage,
                cause = throwable
            )
        }
    }

    private fun buildSupabaseErrorMessage(
        prefix: String,
        throwable: Throwable
    ): String {
        return when (throwable) {
            is PostgrestRestException -> {
                "$prefix code=${throwable.code}, hint=${throwable.hint}, details=${throwable.details}, status=${throwable.statusCode}, error=${throwable.error}, description=${throwable.description}"
            }
            is RestException -> {
                "$prefix status=${throwable.statusCode}, error=${throwable.error}, description=${throwable.description}"
            }
            else -> {
                "$prefix ${throwable.message ?: throwable::class.java.simpleName}"
            }
        }
    }
}

class BookPersistenceException(
    override val message: String,
    override val cause: Throwable? = null
) : Exception(message, cause)

@Serializable
private data class SupabaseBookRow(
    val id: Long? = null,
    val isbn: String? = null,
    val title: String? = null,
    val author: String? = null,
    @SerialName("pages")
    val pages: Int? = null,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    @SerialName("created_at")
    val createdAt: String? = null
)

@Serializable
private data class SupabaseBookInsertPayload(
    @SerialName("title")
    val title: String,
    @SerialName("author")
    val author: String,
    @SerialName("isbn")
    val isbn: String,
    @SerialName("pages")
    val pages: Int,
    @SerialName("imageUrl")
    val imageUrl: String? = null
)
