package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : BookRepository {

    override fun getAllBooks(): Flow<List<Book>> = flow {
        try {
            val books = supabase.postgrest["books"].select().decodeList<Book>()
            android.util.Log.d("SUPABASE", "Books loaded: ${books.size}")
            emit(books)
        } catch (e: Exception) {
            android.util.Log.e("SUPABASE", "Error: ${e.message}", e)
            emit(emptyList())
        }
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return null
    }

    override fun addBook(book: Book) {
    }

}