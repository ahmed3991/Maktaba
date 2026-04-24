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
            status = "Reading", 
            progress = 45,
            category = "Software Engineering",
            imageUrl = "https://m.media-amazon.com/images/I/41xShlnTZTL._SX379_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780201616224", 
            title = "The Pragmatic Programmer", 
            nbPages = 352, 
            status = "Want to Read",
            progress = 0,
            category = "Software Engineering",
            imageUrl = "https://m.media-amazon.com/images/I/41as+4o7reL._SX396_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780134494166", 
            title = "Design Patterns", 
            nbPages = 395, 
            status = "Finished",
            progress = 100,
            category = "Software Engineering",
            imageUrl = "https://m.media-amazon.com/images/I/51szD9HC9pL._SX395_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780134757599", 
            title = "Refactoring", 
            nbPages = 448, 
            status = "Want to Read",
            progress = 0,
            category = "Software Engineering",
            imageUrl = "https://m.media-amazon.com/images/I/41T9OC6vM1L._SX395_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9782409029103", 
            title = "Kotlin Moderne", 
            nbPages = 400, 
            status = "Reading",
            progress = 15,
            category = "Mobile Development",
            imageUrl = "https://m.media-amazon.com/images/I/61M6EOn86fL._SY466_.jpg"
        )
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
    }
    
    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(1000)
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
