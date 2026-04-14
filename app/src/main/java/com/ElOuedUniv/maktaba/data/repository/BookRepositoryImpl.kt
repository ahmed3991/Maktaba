package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val _booksList = mutableListOf<Book>(
        Book(
            isbn = "9780132350884",
            title = "Clean Code",
            nbPages = 464,
            imageUrl = "https://books.google.com/books/content?id=hjEFCAAAQBAJ&printsec=frontcover&img=1&zoom=1"
        ),
        Book(
            isbn = "9780134494166",
            title = "Clean Architecture",
            nbPages = 432,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780134494166-M.jpg"
        ),
        Book(
            isbn = "9780262033848",
            title = "Introduction to Algorithms",
            nbPages = 1312,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780262033848-M.jpg"
        ),
        Book(
            isbn = "9780073523323",
            title = "Database System Concepts",
            nbPages = 1376,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780073523323-M.jpg"
        ),
        Book(
            isbn = "9780132126953",
            title = "Computer Networks",
            nbPages = 960,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780132126953-M.jpg"
        ),
        Book(
            isbn = "9781118063330",
            title = "Operating System Concepts",
            nbPages = 976,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781118063330-M.jpg"
        ),
        Book(
            isbn = "9780134685991",
            title = "Effective Java",
            nbPages = 412,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780134685991-M.jpg"
        ),
        Book(
            isbn = "9780596007126",
            title = "Head First Design Patterns",
            nbPages = 638,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780596007126-M.jpg"
        ),
        Book(
            isbn = "9780135957059",
            title = "The Pragmatic Programmer",
            nbPages = 352,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780135957059-M.jpg"
        ),
        Book(
            isbn = "9781617293290",
            title = "Kotlin in Action",
            nbPages = 360,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781617293290-M.jpg"
        ),
        Book(
            isbn = "9780137081073",
            title = "The Clean Coder",
            nbPages = 256,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780137081073-M.jpg"
        )
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
    }
    
    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(300)
        emitAll(booksFlow)
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return _booksList.find { it.isbn == isbn }
    }

    override fun addBook(book: Book) {
        val bookWithImage = if (book.imageUrl.isNullOrBlank()) {
            book.copy(imageUrl = "https://covers.openlibrary.org/b/isbn/${book.isbn}-M.jpg")
        } else book
        
        _booksList.add(bookWithImage)
        booksFlow.tryEmit(_booksList.toList())
    }
}
