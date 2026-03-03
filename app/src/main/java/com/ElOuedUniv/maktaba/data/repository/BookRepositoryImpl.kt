package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl : BookRepository {

    private val booksList = listOf(
        Book(isbn = "9780132350884", title = "Clean Code", nbPages = 464),
        Book(isbn = "9780135957059", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "9780201633610", title = "Design Patterns", nbPages = 395),
        Book(isbn = "9780201485677", title = "Refactoring", nbPages = 464),
        Book(isbn = "9781492078005", title = "Head First Design Patterns", nbPages = 632),
        Book(isbn = "9780262033848", title = "Introduction to Algorithms (CLRS)", nbPages = 1312),
        Book(isbn = "9781617292231", title = "Grokking Algorithms", nbPages = 256),
        Book(isbn = "9781848000698", title = "The Algorithm Design Manual", nbPages = 736),
        Book(isbn = "9780321573513", title = "Algorithms (4th Edition)", nbPages = 992),
        Book(isbn = "9780201896831", title = "The Art of Computer Programming", nbPages = 672)
    )

    
    override fun getAllBooks(): List<Book> {
        return booksList
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}

