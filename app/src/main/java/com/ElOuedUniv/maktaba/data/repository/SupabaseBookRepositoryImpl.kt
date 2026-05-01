package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.UUID
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient,
    @ApplicationContext private val context: Context
) : BookRepository {

    override fun getAllBooks(): List<Book> {
        return runBlocking {
            try {
                supabaseClient.from("books").select().decodeList<Book>()
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
    }

    override fun getBooks(): Flow<List<Book>> = flow {
        emit(getAllBooks())
    }

    override suspend fun addBook(book: Book) {
        try {
            var finalImageUrl = book.imageUrl
            if (finalImageUrl?.startsWith("content://") == true) {
                val uri = android.net.Uri.parse(finalImageUrl)
                val bytes = context.contentResolver.openInputStream(uri)?.readBytes()
                if (bytes != null) {
                    val fileName = "${UUID.randomUUID()}.jpg"
                    supabaseClient.storage.from("Maktaba").upload(fileName, bytes)
                    finalImageUrl = supabaseClient.storage.from("Maktaba").publicUrl(fileName)
                }
            }
            val bookToInsert = book.copy(imageUrl = finalImageUrl)
            supabaseClient.from("books").insert(bookToInsert)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return runBlocking {
            try {
                supabaseClient.from("books").select {
                    filter {
                        eq("isbn", isbn)
                    }
                }.decodeSingleOrNull<Book>()
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }

    override fun getLongBooks(): List<Book> {
        return runBlocking {
            try {
                supabaseClient.from("books").select {
                    filter {
                        gt("nbPages", 400)
                    }
                }.decodeList<Book>()
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
    }
}
