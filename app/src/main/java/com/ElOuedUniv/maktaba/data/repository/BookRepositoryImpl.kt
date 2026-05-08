
<<<<<<< HEAD
package com.ElOuedUniv.maktaba.data.repository
import android.content.Context
import android.net.Uri
import android.util.Log  // ← أضف هذا
=======
import com.ElOuedUniv.maktaba.R
>>>>>>> TP4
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

<<<<<<< HEAD
    override fun getAllBooks(): Flow<List<Book>> = flow {

        val books = supabase.postgrest["books"]
            .select()
            .decodeList<Book>()
        emit(books)
=======
    private val _booksList = mutableListOf(
        Book(isbn = "9780136083221", title = "Clean Code", nbPages = 431,
            imageUrl = "res:${R.drawable.book_clean_code}"),
        Book(isbn = "9780135957059", title = "The Pragmatic Programmer", nbPages = 352,
            imageUrl = "res:${R.drawable.book_pragmatic}"),
        Book(isbn = "0201633612", title = "Design Patterns", nbPages = 395,
            imageUrl = "res:${R.drawable.book_design_patterns}"),
        Book(isbn = "9780201485677", title = "Refactoring", nbPages = 464,
            imageUrl = "res:${R.drawable.book_refactoring}"),
        Book(isbn = "9781492078005", title = "Head First Design Patterns", nbPages = 672,
            imageUrl = "res:${R.drawable.book_head_first}"),
        Book(isbn = "9780262046305", title = "Introduction to Algorithms Cormen", nbPages = 1312,
            imageUrl = "res:${R.drawable.book_algorithms}"),
        Book(isbn = "9781934356364", title = "Learn to Program", nbPages = 230,
            imageUrl = "res:${R.drawable.book_learn_program}"),
        Book(isbn = "9780262518802", title = "Algorithms Unlocked", nbPages = 240,
            imageUrl = "res:${R.drawable.book_algorithms_unlocked}"),
        Book(isbn = "9780134340012", title = "How to Solve it by Computer", nbPages = 442,
            imageUrl = "res:${R.drawable.book_how_to_solve}"),
        Book(isbn = "9780735619678", title = "Code Complete", nbPages = 914,
            imageUrl = "res:${R.drawable.book_code_complete}")
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
    }

    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(2000)
        emitAll(booksFlow)
>>>>>>> TP4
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
<<<<<<< HEAD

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
=======
}
>>>>>>> TP4
