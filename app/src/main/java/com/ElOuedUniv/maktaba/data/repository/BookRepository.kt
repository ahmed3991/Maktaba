package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
class BookRepository {

    private val booksList = listOf(
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-13-595705-9", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0-321-70069-8", title = "Design Patterns", nbPages = 416),
        Book(isbn = "978-0-13-475759-9", title = "Refactoring", nbPages = 448),
        Book(isbn = "978-1-4920-7800-5", title = "Head First Design Patterns", nbPages = 669),
        Book(isbn = "978-0-262-03384-8", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-0-13-468599-1", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-1-61729-329-0", title = "Kotlin in Action", nbPages = 360),
        Book(isbn = "978-0-13-470605-4", title = "Android Programming: The Big Nerd Ranch Guide", nbPages = 695),
        Book(isbn = "978-0-07-802215-9", title = "Database System Concepts", nbPages = 1376)
    )

    fun getAllBooks(): List<Book> {
        return booksList
    }

    fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }


}
