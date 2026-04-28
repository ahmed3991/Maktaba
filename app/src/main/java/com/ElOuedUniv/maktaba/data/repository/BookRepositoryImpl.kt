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
            imageUrl = "https://m.media-amazon.com/images/I/41xShlnTZTL._SX376_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780135957059", 
            title = "The Pragmatic Programmer", 
            nbPages = 352,
            imageUrl = "https://m.media-amazon.com/images/I/41as+4EBUtL._SX396_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780201633610", 
            title = "Design Patterns", 
            nbPages = 395,
            imageUrl = "https://m.media-amazon.com/images/I/51szD9HC9pL._SX395_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780134757599", 
            title = "Refactoring", 
            nbPages = 448,
            imageUrl = "https://m.media-amazon.com/images/I/41S7mOAtv0L._SX396_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9781491910771", 
            title = "Head First Design Patterns", 
            nbPages = 672,
            imageUrl = "https://m.media-amazon.com/images/I/516VfJpS92L._SX404_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "9780134494166", 
            title = "Clean Architecture", 
            nbPages = 432,
            imageUrl = "https://m.media-amazon.com/images/I/41-sN3LKV5L._SX379_BO1,204,203,200_.jpg"
        )
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
    }
    
    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(1000) // Simulate delay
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
