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
        Book(isbn = "9780132764094", title = "Clean Code", nbPages = 496),
        Book(isbn = "9782322017225", title = "The Pragmatic Programmer", nbPages = 540),
        Book(isbn = "9781484236215", title = " Design Patterns", nbPages = 207),
        Book(isbn = "9780596008741", title = "Refactoring", nbPages = 220),
        Book(isbn = "9780596007126", title = "Head First Design Patterns", nbPages =638),
        Book(isbn = "9780134171500", title = "Android Programming: The Big Nerd Ranch Guide", nbPages = 600),


    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList)
    }

    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(2000) // Simulate delay
        emitAll(booksFlow)
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return _booksList.find { it.isbn == isbn }
    }

    override fun addBook(book: Book) {
        _booksList.add(book)
        booksFlow.tryEmit(_booksList.toList())
    }


}