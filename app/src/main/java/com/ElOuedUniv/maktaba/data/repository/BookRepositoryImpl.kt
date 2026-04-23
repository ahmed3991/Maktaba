package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl : BookRepository {

    private val booksList = listOf(
        Book(isbn = "978-0-13-468599-1", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-20-161622-4", title = "The Pragmatic Programmer", nbPages = 410),
        Book(isbn = "978-0-20-163361-0", title = "Design Patterns", nbPages = 433),
        Book(isbn = "978-0-20-148567-7", title = "Refactoring", nbPages = 309),
        Book(isbn = "978-0-59-600712-6", title = "Head First Design Patterns", nbPages = 473),
        Book(isbn = "978-1-49-195035-7", title = "Learning React", nbPages = 350),
        Book(isbn = "978-0-13-468599-1", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-1-61-729494-5", title = "Spring in Action", nbPages = 520),
        Book(isbn = "978-1-44-933181-8", title = "Learning JavaScript Design Patterns", nbPages = 254),
        Book(isbn = "978-0-13-449416-6", title = "Clean Architecture: A Craftsman's Guide to Software Structure and Design", nbPages = 432)
    )

    override fun getAllBooks(): List<Book> {
        return booksList
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}
