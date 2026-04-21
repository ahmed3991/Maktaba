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
            isbn = "978-0132350884", 
            title = "Clean Code", 
            nbPages = 464, 
            imageUrl = "https://m.media-amazon.com/images/I/41xShlnTZTL._SX376_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0135957059", 
            title = "The Pragmatic Programmer", 
            nbPages = 352,
            imageUrl = "https://m.media-amazon.com/images/I/41as+4pfBML._SX396_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0201633610", 
            title = "Design Patterns", 
            nbPages = 395,
            imageUrl = "https://m.media-amazon.com/images/I/51szD9HC9pL._SX395_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0134757599", 
            title = "Refactoring", 
            nbPages = 448,
            imageUrl = "https://m.media-amazon.com/images/I/41ODuS7sh6L._SX398_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-1492040255", 
            title = "Head First Design Patterns", 
            nbPages = 672,
            imageUrl = "https://m.media-amazon.com/images/I/61APZ9HHTXL._SX396_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0262033848", 
            title = "Introduction to Algorithms", 
            nbPages = 1312,
            imageUrl = "https://m.media-amazon.com/images/I/41v3oXaeSXL._SX442_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0134494166", 
            title = "Clean Architecture", 
            nbPages = 432,
            imageUrl = "https://m.media-amazon.com/images/I/41-sN-m7K5L._SX375_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-1617293290", 
            title = "Kotlin in Action", 
            nbPages = 360,
            imageUrl = "https://m.media-amazon.com/images/I/41u6O6E1NLL._SX397_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0134685991", 
            title = "Effective Java", 
            nbPages = 416,
            imageUrl = "https://m.media-amazon.com/images/I/41S7S4kXU6L._SX376_BO1,204,203,200_.jpg"
        ),
        Book(
            isbn = "978-0134706054", 
            title = "Android Programming: The Big Nerd Ranch Guide", 
            nbPages = 592,
            imageUrl = "https://m.media-amazon.com/images/I/51W13XovH1L._SX376_BO1,204,203,200_.jpg"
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

    override fun searchBooksByTitle(query: String): List<Book> {
        return _booksList.filter { it.title.contains(query, ignoreCase = true) }
    }

    override fun getLongBooks(): List<Book> {
        return _booksList.filter { it.nbPages > 400 }
    }
}
