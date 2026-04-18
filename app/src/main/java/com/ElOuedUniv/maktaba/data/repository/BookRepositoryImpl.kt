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
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-201-61622-4", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0-201-63361-0", title = "Design Patterns", nbPages = 395),
        Book(isbn = "978-0-201-48567-7", title = "Refactoring", nbPages = 448),
        Book(isbn = "978-0-596-00712-6", title = "Head First Design Patterns", nbPages = 694),

        Book(isbn = "978-1-59327-950-9", title = "Automate the Boring Stuff with Python", nbPages = 592),
        Book(isbn = "978-0-13-449416-6", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-1-491-94728-6", title = "Python Crash Course", nbPages = 544),
        Book(isbn = "978-1-491-92428-6", title = "JavaScript: The Good Parts", nbPages = 176),
        Book(isbn = "978-1-59327-599-0", title = "Eloquent JavaScript", nbPages = 472)
    )

    private val _booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList)
    }
    
    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(2000) // Simulate delay
        emit(_booksList.toList())
        _booksFlow.collect { updatedList ->
            emit(updatedList)
        }
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return _booksList.find { it.isbn == isbn }
    }

    override suspend fun addBook(book: Book) {
        _booksList.add(book)
        _booksFlow.emit(_booksList.toList())
    }
}

