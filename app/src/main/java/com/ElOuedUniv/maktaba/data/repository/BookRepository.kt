package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepository {

    private val booksList = listOf(
        Book("9780132350884", "Clean Code", 464),
        Book("9780135957059", "The Pragmatic Programmer", 352),
        Book("9780201633610", "Design Patterns", 395),
        Book("9780134757599", "Refactoring: Improving the Design of Existing Code", 448),
        Book("9780262033848", "Introduction to Algorithms", 1312),


        Book("9781492078005", "Kotlin Programming: The Big Nerd Ranch Guide", 480),
        Book("9780596007126", "Head First Design Patterns", 694)

    )

    fun getAllBooks(): List<Book> {
        return booksList
    }


    fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
    fun getLongBooks(): List<Book> {
        return booksList.filter { it.nbPages > 400 }
    }
}