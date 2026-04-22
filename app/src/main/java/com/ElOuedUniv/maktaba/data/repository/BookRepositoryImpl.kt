package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl : BookRepository {

    private val booksList = listOf(


        // Exercise 1: Completing the 5 starter books
        Book(
            isbn = "978-0-13-235088-4",
            title = "Clean Code",
            nbPages = 464
        ),
        Book(
            isbn = "978-0-13-595705-9",
            title = "The Pragmatic Programmer",
            nbPages = 352
        ),
        Book(
            isbn = "978-0-26-251087-5",
            title = "Structure and Interpretation of Computer Programs",
            nbPages = 657
        ),
        Book(
            isbn = "978-0-20-163361-0",
            title = "Design Patterns: Elements of Reusable Object-Oriented Software",
            nbPages = 395
        ),
        Book(
            isbn = "978-0-13-475759-9",
            title = "Refactoring: Improving the Design of Existing Code",
            nbPages = 448
        ),

        // Exercise 2: Adding 5 more books
        Book(
            isbn = "978-0-13-449416-6",
            title = "Clean Architecture",
            nbPages = 432
        ),
        Book(
            isbn = "978-0-26-203384-8",
            title = "Introduction to Algorithms",
            nbPages = 1312
        ),
        Book(
            isbn = "978-1-61-729494-5",
            title = "Grokking Algorithms",
            nbPages = 288
        ),
        Book(
            isbn = "978-0-13-468599-1",
            title = "Effective Java",
            nbPages = 416
        ),
        Book(
            isbn = "978-1-49-191077-1",
            title = "Head First Design Patterns",
            nbPages = 672
        )
    )
    override fun getAllBooks(): List<Book> {
        return booksList
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}

