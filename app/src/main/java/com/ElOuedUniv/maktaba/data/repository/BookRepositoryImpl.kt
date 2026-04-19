package com.ElOuedUniv.maktaba.data.repository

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
            isbn = "9780132350884", 
            title = "Clean Code", 
            nbPages = 464, 
            imageUrl = "https://picsum.photos/id/1/300/450"
        ),
        Book(
            isbn = "9780201616224", 
            title = "Pragmatic Programmer", 
            nbPages = 352, 
            imageUrl = "https://picsum.photos/id/2/300/450"
        ),
        Book(
            isbn = "9780596007126", 
            title = "Head First Design Patterns", 
            nbPages = 694, 
            imageUrl = "https://picsum.photos/id/3/300/450"
        ),
        Book(
            isbn = "9780134757599", 
            title = "Refactoring", 
            nbPages = 448, 
            imageUrl = "https://picsum.photos/id/4/300/450"
        ),
        Book(
            isbn = "9780134494166", 
            title = "Clean Architecture", 
            nbPages = 432, 
            imageUrl = "https://picsum.photos/id/5/300/450"
        ),
        Book(
            isbn = "9780137081073", 
            title = "The Clean Coder", 
            nbPages = 256, 
            imageUrl = "https://picsum.photos/id/6/300/450"
        )
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
    }
    
    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(500)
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
