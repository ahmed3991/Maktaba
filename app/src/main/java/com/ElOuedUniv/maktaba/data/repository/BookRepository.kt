package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepository {
    private val booksList = listOf(
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-201-61622-4", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0-13-449416-6", title = "Clean Architecture", nbPages = 432),
        Book(isbn = "978-1-61729-453-2", title = "Kotlin in Action", nbPages = 360),
        Book(isbn = "978-1-119-29961-5", title = "Android Development", nbPages = 500),
        Book(isbn = "978-0-262-03384-8", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-0-596-00920-5", title = "Head First Design Patterns", nbPages = 694),
        Book(isbn = "978-0-13-597444-5", title = "Effective Java", nbPages = 412),
        Book(isbn = "978-0-262-53305-8", title = "Structure and Interpretation of Computer Programs", nbPages = 657),
        Book(isbn = "978-1-491-95029-6", title = "Programming Rust", nbPages = 622)
    )

    fun getAllBooks(): List<Book> {
        return booksList
    }
}
