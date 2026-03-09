package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl : BookRepository {

    private val booksList = listOf(
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-201-61622-4", title = "The Pragmatic Programmer", nbPages = 353),
        Book(isbn = "978-0-13-110362-7", title = "The C Programming Language", nbPages = 694),
        Book(isbn = "978-0-262-03384-8", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-1-93778-534-0", title = "Android Programming: The Big Nerd Ranch Guide", nbPages = 672),
        Book(isbn = "978-1-4919-1889-0", title = "Design Patterns: Elements of Reusable Object-Oriented Software", nbPages = 395),
        Book(isbn = "978-0-596-52068-7", title = "Head First Design Patterns", nbPages = 694),
        Book(isbn = "978-1-4919-1886-9", title = "Refactoring: Improving the Design of Existing Code", nbPages = 448),
        Book(isbn = "978-1-4493-8675-0", title = "Java Concurrency in Practice", nbPages = 384),
        Book(isbn = "978-1-4919-0562-3", title = "Pro Git", nbPages = 458),
        Book(isbn = "978-1-59327-599-0", title = "Automate the Boring Stuff with Python", nbPages = 504),
        Book(isbn = "978-1-4919-1196-9", title = "Python Crash Course", nbPages = 544),
        Book(isbn = "978-1-61729-285-3", title = "Learning SOL", nbPages = 320),
        Book(isbn = "978-0-13-468599-1", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-1-61729-329-4", title = "Kotlin in Action", nbPages = 360)
    )

    override fun getAllBooks(): List<Book> = booksList

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}