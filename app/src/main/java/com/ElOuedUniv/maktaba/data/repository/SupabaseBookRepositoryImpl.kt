package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : BookRepository {

    // 📤 Add Book + Upload Image
    override suspend fun addBook(book: Book, imageBytes: ByteArray?) {

        var imageUrl: String? = null

        if (imageBytes != null) {

            val fileName = "book_${System.currentTimeMillis()}.jpg"

            supabase.storage
                .from("book_covers")
                .upload(
                    path = fileName,
                    data = imageBytes,
                    upsert = true
                )

            imageUrl = supabase.storage
                .from("book_covers")
                .publicUrl(fileName)
        }

        supabase.from("books")
            .insert(book.copy(imageUrl = imageUrl))
    }

    // 📚 Get all books
    override fun getAllBooks(): Flow<List<Book>> = flow {
        try {
            val books = supabase.from("books")
                .select()
                .decodeList<Book>()

            emit(books)

        } catch (e: Exception) {
            emit(emptyList()) // مهم باش ما يطيحش التطبيق
        }
    }

    // 🔍 Get book by ISBN
    override suspend fun getBookByIsbn(isbn: String): Book? {
        return try {
            supabase.from("books")
                .select {
                    filter {
                        eq("isbn", isbn)
                    }
                }
                .decodeList<Book>()
                .firstOrNull()

        } catch (e: Exception) {
            null
        }
    }
}