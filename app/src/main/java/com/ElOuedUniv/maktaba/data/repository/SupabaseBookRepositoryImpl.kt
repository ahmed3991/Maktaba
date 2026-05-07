package com.ElOuedUniv.maktaba.data.repository

import android.util.Log
import com.ElOuedUniv.maktaba.data.model.Book
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.ExperimentalCoroutinesApi

@Singleton
class SupabaseBookRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : BookRepository {

    private val _refreshTrigger = MutableSharedFlow<Unit>(replay = 1).apply { tryEmit(Unit) }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun getAllBooks(): Flow<List<Book>> = _refreshTrigger
        .flatMapLatest {
            flow {
                try {
                    // تم تغيير اسم الجدول إلى Book كما طلبت
                    val response = supabaseClient.postgrest.from("books").select()
                    val books = response.decodeList<Book>()
                    emit(books)
                } catch (e: Exception) {
                    Log.e("SupabaseRepo", "Fetch error: ${e.message}")
                    emit(emptyList())
                }
            }
        }
        .flowOn(Dispatchers.IO)

    override suspend fun getBookByIsbn(isbn: String): Book? = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = supabaseClient.postgrest.from("books")
                .select { filter { eq("Isbn", isbn) } }
            response.decodeSingleOrNull<Book>()
        } catch (e: Exception) {
            Log.e("SupabaseRepo", "Get book error: ${e.message}")
            null
        }
    }

    override suspend fun addBook(book: Book) {
        withContext(Dispatchers.IO) {
            try {
                // استخدام اسم الجدول Book
                supabaseClient.postgrest.from("books").insert(book)
                _refreshTrigger.emit(Unit)
            } catch (e: Exception) {
                Log.e("SupabaseRepo", "Insert error: ${e.message}")
                throw e // نلقي الخطأ ليظهر في الواجهة
            }
        }
    }

    override suspend fun deleteBook(isbn: String): Boolean = withContext(Dispatchers.IO) {
        try {
            supabaseClient.postgrest.from("books").delete { filter { eq("Isbn", isbn) } }
            _refreshTrigger.emit(Unit)
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun addBookWithFiles(
        title: String,
        isbn: String,
        nbPages: Int,
        imageBytes: ByteArray?,
        pdfBytes: ByteArray?
    ): Boolean = false
}
