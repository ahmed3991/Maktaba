package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl : BookRepository {

    private val booksList =  listOf(
        Book(
            isbn = "978-0132350884",
            title = "Clean Code",
            nbPages = 464
        ),
        Book(
            isbn = "978-0201616224",
            title = "The Pragmatic Programmer",
            nbPages = 352
        ),
        Book(
            isbn = "978-0596007126",
            title = "Head First Design Patterns",
            nbPages = 694
        ),
        Book(
            isbn = "978-0134757599",
            title = "Refactoring",
            nbPages = 448
        )

    )
    
    override fun getAllBooks(): List<Book> {
        return booksList
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}

