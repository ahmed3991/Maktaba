package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.R
import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val _booksList = mutableListOf(
        Book(
            isbn = "978-0132350884",
            title = "Clean Code",
            nbPages = 464,
            progress = 100,
            imageRes = R.drawable.cleancode
        ),
        Book(
            isbn = "978-0201616224",
            title = "The Pragmatic Programmer",
            nbPages = 352,
            progress = 45,
            imageRes = R.drawable.thepragmaticprogrammer
        ),
        Book(
            isbn = "978-0596007126",
            title = "Head First Design Patterns",
            nbPages = 694,
            progress = 10,
            imageRes = R.drawable.headfirstdesignpatterns
        ),
        Book(
            isbn = "978-0134757599",
            title = "Refactoring",
            nbPages = 448,
            progress = 0,
            imageRes = R.drawable.refactoring
        ),
        Book(
            isbn = "978-0321356680",
            title = "Effective Java",
            nbPages = 416,
            progress = 0,
            imageRes = R.drawable.effectivejava
        )
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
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
