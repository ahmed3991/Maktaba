package com.ElOuedUniv.maktaba.data.repository

import android.content.Context
import android.net.Uri
import com.ElOuedUniv.maktaba.data.model.Book
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient,
    @ApplicationContext private val context: Context
) : BookRepository {

    override fun getAllBooks(): Flow<List<Book>> = flow {

        val books = supabase
            .from("books")
            .select()
            .decodeList<Book>()
        emit(books)
    }

    override suspend fun getBookByIsbn(isbn: String): Book? {
        return try {
            supabase.from("books").select {
                filter { eq("isbn", isbn) }
            }.decodeSingleOrNull<Book>()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun addBook(book: Book, imageUri: Uri?) {
        var finalBook = book

        if (imageUri != null) {
            try {
                val fileName = "book_${System.currentTimeMillis()}.jpg"
                val bucket = supabase.storage.from("book_covers")

                val inputStream = context.contentResolver.openInputStream(imageUri)
                val bytes = inputStream?.readBytes()
                inputStream?.close()

                if (bytes != null) {
                    bucket.upload(fileName, bytes)
                    val url = bucket.publicUrl(fileName)
                    finalBook = book.copy(imageUrl = url)
                }
            } catch (e: Exception) {
                e.printStackTrace()

            }
        }


        try {
            supabase.from("books").insert(finalBook)
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}
