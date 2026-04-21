package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val _booksList = mutableListOf(
        Book(isbn = "9780132350884" , title = "Clean Code", nbPages = 464),
        Book(isbn = "9780135956915", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "9780201633610", title = "Design Patterns", nbPages = 395),
        Book(isbn = "9780134757599", title = "Refactoring", nbPages = 448),
        Book(isbn = "9781492078005", title = "Head First Design Patterns", nbPages = 694),
        Book(isbn = "9780134685991", title = "effective java ", nbPages = 416),
        Book(isbn = "9780201633610", title = "Design Patterns: Elements of Reusable Object-Oriented Software", nbPages = 395),
        Book(isbn = "9780262033848", title = " introduction to algorithms", nbPages = 1312),
        Book(isbn = "9781491950357", title = "designing data-Intensive applications ", nbPages = 616),
        Book(isbn = "9780134494166", title = "kotlin Programming The Big Nerd Ranch Guide ", nbPages = 552),
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1)
        .apply { tryEmit(_booksList) }

    override fun getAllBooks(): Flow<List<Book>> = booksFlow


    override fun getBookByIsbn(isbn: String): Book? {
        return _booksList.find { it.isbn == isbn }
    }

    override  fun addBook(book: Book) {
        _booksList.add(book)
        booksFlow.tryEmit(_booksList.toList())
        _booksList.add(book)

    }
}

