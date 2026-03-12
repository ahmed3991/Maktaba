package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
open class BookRepository {
    private val booksList = listOf(
        Book(isbn = "978-0132350884", title = "Clean Code", nbPages = 464),
    Book(isbn = "978-0135957059", title = "The Pragmatic Programmer", nbPages = 352),
    Book(isbn = "978-0201633610", title = "Design Patterns", nbPages = 395),
    Book(isbn = "978-0134757599", title = "Refactoring", nbPages = 448),
    Book(isbn = "978-1492078005", title = "Head First Design Patterns", nbPages = 672),
    Book(isbn = "978-02625108", title = "Structure and Interpretation of Computer Programs", nbPages =657 ),
    Book(isbn = "978-07356196", title = "Code Complete: A Practical Handbook of Software Construction", nbPages =960 ),
    Book(isbn = "978-0262046305", title = "Introduction to Algorithms (4th edition)", nbPages = 1312),
    Book(isbn = "978-0078022159", title = "Database System Concepts", nbPages = 1376),
    Book(isbn = "978-01359745", title = "Android Programming: The Big Nerd Ranch Guide (4th Edition)", nbPages =714 )
    )
    open fun getAllBooks(): List<Book> {
        return booksList
    }
    open fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}
