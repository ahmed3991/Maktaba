package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : BookRepository {

    override fun getAllBooks(): Flow<List<Book>> = flow {
        val result = supabase
            .from("books")
            .select()
            .decodeList<Book>()

        emit(result)
    }

    override suspend fun getBookByIsbn(isbn: String): Book? {
        return supabase
            .from("books")
            .select {
                filter {
                    eq("isbn", isbn)
                }
            }
            .decodeSingleOrNull()
    }

    override suspend fun addBook(
        book: Book,
        coverImageBytes: ByteArray?,
        coverImageExtension: String?
    ) {
        supabase
            .from("books")
            .insert(book)
    }
}