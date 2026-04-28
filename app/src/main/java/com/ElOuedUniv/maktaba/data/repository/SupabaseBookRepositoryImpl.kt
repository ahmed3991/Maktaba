package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : BookRepository {

    private val refreshSignal = MutableSharedFlow<Unit>(replay = 1).apply { tryEmit(Unit) }

    override fun getAllBooks(): Flow<List<Book>> = flow {
        refreshSignal.collect {
            val books = supabaseClient.postgrest["books"]
                .select()
                .decodeList<Book>()
            emit(books)
        }
    }

    override suspend fun getBookByIsbn(isbn: String): Book? {
        return supabaseClient.postgrest["books"]
            .select {
                filter {
                    eq("isbn", isbn)
                }
            }
            .decodeSingleOrNull<Book>()
    }

    override suspend fun addBook(book: Book) {
        supabaseClient.postgrest["books"].insert(book)
        refreshSignal.emit(Unit)
    }

    override suspend fun deleteBook(isbn: String) {
        supabaseClient.postgrest["books"].delete {
            filter {
                eq("isbn", isbn)
            }
        }
        refreshSignal.emit(Unit)
    }

    suspend fun uploadBookCover(isbn: String, byteArray: ByteArray): String {
        val bucket = supabaseClient.storage.from("book_covers")
        val fileName = "$isbn.jpg"
        
        bucket.upload(fileName, byteArray) {
            upsert = true
        }
        
        return bucket.publicUrl(fileName)
    }
}
