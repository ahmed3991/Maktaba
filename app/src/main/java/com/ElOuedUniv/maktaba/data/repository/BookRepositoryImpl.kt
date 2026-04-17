package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val booksList = mutableListOf(
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-13-595705-9", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0-201-63361-0", title = "Design Patterns", nbPages = 416),
        Book(isbn = "978-0-13-475759-9", title = "Refactoring", nbPages = 448),
        Book(isbn = "978-0-596-00712-6", title = "Head First Design Patterns", nbPages = 692),
        Book(isbn = "978-0-13-468599-1", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-0-262-04630-5", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-1-61729-329-0", title = "Kotlin in Action", nbPages = 360),
        Book(isbn = "978-1-491-90306-3", title = "Designing Data-Intensive Applications", nbPages = 616),
        Book(isbn = "978-1-61729-223-1", title = "Grokking Algorithms", nbPages = 256)
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(booksList.toList())
    }
    
    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(2000) // Simulate delay
        emitAll(booksFlow)
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }

    override fun addBook(book: Book) {
        booksList.add(book)
        booksFlow.tryEmit(booksList.toList())
    }
}

