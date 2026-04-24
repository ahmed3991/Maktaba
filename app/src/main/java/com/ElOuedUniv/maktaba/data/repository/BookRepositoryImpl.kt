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

            isbn = "1254731212423",
            title = "Clean Code",
            nbPages = 50,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780132350884-L.jpg",
            status = "Reading",
            description = "A guide to writing clean, readable, and maintainable code.",
            pagesRead = 6
        ),
        Book(

            isbn = "1478523691234",
            title = "The Pragmatic Programmer",
            nbPages = 320,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780201616224-L.jpg",
            status = "Finished",
            description = "Improves coding and software development skills.",
            pagesRead =320
        ),
        Book(

            isbn = "1782453861254",
            title = "Design Patterns",
            nbPages = 200,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780201633610-L.jpg",
            status = "Reading",
            description = "Explains reusable solutions to common software design problems.",
            pagesRead = 80
        ),
        Book(

            isbn = "1234567890521",
            title = "Refactoring",
            nbPages = 190,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780201485677-L.jpg",
            status = "Reading",
            description = "Improving existing code without changing its behavior.",
            pagesRead = 20
        ),
        Book(

            isbn = "1478963258526",
            title = "Head First Design Patterns",
            nbPages = 400,
            imageUrl = "https://m.media-amazon.com/images/I/91quawUTiVL._AC_UY327_FMwebp_QL65_.jpg",
            status = "Finished",
            description = "Learn design patterns in a simple and visual way.",
            pagesRead = 400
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
