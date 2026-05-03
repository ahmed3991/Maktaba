package com.ElOuedUniv.maktaba.data.repository

import android.content.Context
import android.net.Uri
import com.ElOuedUniv.maktaba.data.model.Book
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient,
    @ApplicationContext private val context: Context
) : BookRepository {
    override fun getAllBooks(): Flow<List<Book>> = flow {
        while (true) {
            try {
                val books = supabase.from("books")
                    .select()
                    .decodeList<Book>()
                emit(books)
            } catch (e: Exception) {
                android.util.Log.e("SUPABASE", "Error: ${e.message}")
                emit(emptyList())
            }
            kotlinx.coroutines.delay(3000) // كل 3 ثواني
        }
    }.flowOn(Dispatchers.IO)


    override fun getBookByIsbn(isbn: String): Book? {
        return runBlocking {
            try {
                supabase.from("books")
                    .select {
                        filter { eq("isbn", isbn) }
                    }
                    .decodeSingle<Book>()
            } catch (e: Exception) {
                android.util.Log.e("SUPABASE", "Error getBookByIsbn: ${e.message}")
                null
            }
        }
    }

    override fun addBook(book: Book, imageUri: Uri?) {
        runBlocking {
            try {
                val imageUrl = imageUri?.let { uri ->
                    val bytes = context.contentResolver
                        .openInputStream(uri)?.readBytes()
                    if (bytes != null) {
                        val fileName = "covers/${book.isbn}.jpg"
                        supabase.storage.from("book_covers")
                            .upload(fileName, bytes) {
                                upsert = true
                            }
                        supabase.storage.from("book_covers")
                            .publicUrl(fileName)
                    } else null
                }

                val bookToSave = book.copy(imageUrl = imageUrl)
                supabase.from("books").insert(bookToSave)

            } catch (e: Exception) {
                android.util.Log.e("SUPABASE", "Error addBook: ${e.message}")
            }
        }
    }
    override suspend fun deleteBook(isbn: String) {
        try {
            supabase.from("books")
                .delete {
                    filter { eq("isbn", isbn) }
                }
            android.util.Log.d("SUPABASE", "Book deleted: $isbn")
        } catch (e: Exception) {
            android.util.Log.e("SUPABASE", "Error deleteBook: ${e.message}")
        }
    }
}