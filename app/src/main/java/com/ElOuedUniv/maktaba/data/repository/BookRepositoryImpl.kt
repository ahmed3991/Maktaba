package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookRepositoryImpl @Inject constructor() : BookRepository {

    // قائمة قابلة للتعديل
        private val booksList = mutableListOf(
            Book(
                isbn = "978-0-13-468599-1",
                title = "Clean Code",
                nbPages = 464,
                imageUrl = "https://covers.openlibrary.org/b/isbn/9780132350884-L.jpg"
            ),
    Book(
    isbn = "978-0-20-161622-4",
    title = "The Pragmatic Programmer",
    nbPages = 410,
    imageUrl = "https://covers.openlibrary.org/b/isbn/9780201616224-L.jpg"
    ),
    Book(
    isbn = "978-0-20-163361-0",
    title = "Design Patterns",
    nbPages = 433,
    imageUrl = "https://covers.openlibrary.org/b/isbn/9780201633610-L.jpg"
    ),
    Book(
    isbn = "978-0-20-148567-7",
    title = "Refactoring",
    nbPages = 309,
    imageUrl = "https://covers.openlibrary.org/b/isbn/9780201485677-L.jpg"
    ),
    Book(
    isbn = "978-0-59-600712-6",
    title = "Head First Design Patterns",
    nbPages = 473,
    imageUrl = "https://covers.openlibrary.org/b/isbn/9780596007126-L.jpg"
    )
    )

    // يبث التغييرات تلقائياً
    private val _booksFlow = MutableSharedFlow<List<Book>>(replay = 1)

    init {
        // نبث القائمة الأولية عند البداية
        _booksFlow.tryEmit(booksList)
    }

    override fun getAllBooks(): Flow<List<Book>> {
        return _booksFlow.asSharedFlow()
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }

    override fun addBook(book: Book) {
        booksList.add(book)           // نضيف الكتاب للقائمة
        _booksFlow.tryEmit(booksList) // نبث القائمة الجديدة ✅
    }
}
