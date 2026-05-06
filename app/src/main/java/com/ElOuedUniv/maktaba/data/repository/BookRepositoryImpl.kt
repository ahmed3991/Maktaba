
package com.ElOuedUniv.maktaba.data.repository
import android.content.Context
import android.net.Uri
import android.util.Log  // ← أضف هذا
import com.ElOuedUniv.maktaba.data.model.Book
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.util.UUID
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient,
    @ApplicationContext private val context: Context
) : BookRepository {

    override fun getAllBooks(): Flow<List<Book>> = flow {

        val books = supabase.postgrest["books"]
            .select()
            .decodeList<Book>()
        emit(books)
    }

    override suspend fun getBookByIsbn(isbn: String): Book? {
        return supabase.postgrest["books"]
            .select {
                filter {
                    eq("isbn", isbn)
                }
            }
            .decodeSingleOrNull<Book>()
    }

    override suspend fun addBook(book: Book, imageUri: Uri?) {
        Log.d("BookRepo", "addBook called, imageUri: $imageUri")
        val imageUrl = if (imageUri != null) {
            try {
                uploadImage(imageUri)
            } catch (e: Exception) {
                Log.e("BookRepo", "Image upload failed: ${e.message}")
                null
            }
        } else {
            book.imageUrl
        }
        val bookToInsert = book.copy(imageUrl = imageUrl)
        supabase.postgrest["books"].insert(bookToInsert)
    }

    override suspend fun deleteBook(isbn: String) {
        supabase.postgrest["books"].delete {
            filter {
                eq("isbn", isbn)
            }
        }
    }

    private suspend fun uploadImage(uri: Uri): String {
        try {
            val bytes = context.contentResolver.openInputStream(uri)?.use {
                it.readBytes()
            } ?: throw Exception("Failed to read image")

            Log.d("BookRepo", "bytes size: ${bytes.size}")

            val mimeType = context.contentResolver.getType(uri) ?: "image/jpeg"
            val extension = when (mimeType) {
                "image/png" -> "png"
                "image/webp" -> "webp"
                else -> "jpg"
            }

            val fileName = "books/${UUID.randomUUID()}.$extension"
            Log.d("BookRepo", "uploading to: $fileName")

            // ✅ storage.from بدل storage["..."]
            supabase.storage.from("book-covers").upload(fileName, bytes) {
                upsert = true
            }

            val url = supabase.storage.from("book-covers").publicUrl(fileName)
            Log.d("BookRepo", "url: $url")
            return url

        } catch (e: Exception) {
            Log.e("BookRepo", "UPLOAD ERROR: ${e::class.simpleName}: ${e.message}")
            throw e
        }
    }}