package com.ElOuedUniv.maktaba.data.repository

import android.content.Context
import android.net.Uri
import android.webkit.MimeTypeMap
import com.ElOuedUniv.maktaba.data.local.LocalMaktabaSeeds
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.remote.SupabaseConfig
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.storage.storage
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@Singleton
class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient?,
    private val config: SupabaseConfig,
    @param:ApplicationContext private val context: Context
) : BookRepository {

    private val repositoryScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val fallbackBooks = LocalMaktabaSeeds.books().toMutableList()
    private val booksFlow = MutableStateFlow(
        if (config.isConfigured) emptyList() else fallbackBooks.toList()
    )

    init {
        if (config.isConfigured) {
            refreshBooks()
        }
    }

    override fun getAllBooks(): Flow<List<Book>> = booksFlow

    override fun getBookByIsbn(isbn: String): Book? {
        return booksFlow.value.find { it.isbn == isbn }
    }

    override suspend fun addBook(book: Book, localImageUri: String?) {
        if (!config.isConfigured || supabaseClient == null) {
            val localBook = book.copy(imageUrl = localImageUri ?: book.imageUrl)
            fallbackBooks.removeAll { it.isbn == localBook.isbn }
            fallbackBooks.add(0, localBook)
            booksFlow.value = fallbackBooks.toList()
            return
        }

        val uploadedImageUrl = localImageUri
            ?.takeIf { it.isNotBlank() }
            ?.let { uploadBookCover(it) }

        val bookToInsert = book.copy(imageUrl = uploadedImageUrl ?: book.imageUrl)
        supabaseClient.from(SupabaseConfig.BOOKS_TABLE).insert(bookToInsert)
        refreshBooks()
    }

    private fun refreshBooks() {
        repositoryScope.launch {
            val client = supabaseClient
            if (client == null) {
                booksFlow.value = fallbackBooks.toList()
                return@launch
            }

            runCatching {
                client
                    .from(SupabaseConfig.BOOKS_TABLE)
                    .select {
                        order(column = "title", order = Order.ASCENDING)
                    }
                    .decodeList<Book>()
            }.onSuccess { remoteBooks ->
                booksFlow.value = remoteBooks.ifEmpty { fallbackBooks.toList() }
            }.onFailure {
                if (booksFlow.value.isEmpty()) {
                    booksFlow.value = fallbackBooks.toList()
                }
            }
        }
    }

    private suspend fun uploadBookCover(localImageUri: String): String {
        val client = supabaseClient ?: return localImageUri
        val uri = Uri.parse(localImageUri)
        val inputStream = context.contentResolver.openInputStream(uri) ?: return localImageUri
        val bytes = inputStream.use { it.readBytes() }
        val mimeType = context.contentResolver.getType(uri).orEmpty()
        val extension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType).orEmpty()
            .ifBlank { "jpg" }
        val coverPath = "covers/${UUID.randomUUID()}.$extension"

        client.storage.from(SupabaseConfig.BOOK_COVERS_BUCKET).upload(
            path = coverPath,
            data = bytes
        ) {
            upsert = true
        }

        return client.storage.from(SupabaseConfig.BOOK_COVERS_BUCKET).publicUrl(coverPath)
    }
}
