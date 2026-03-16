package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

/**
 * Repository for managing book data
 * This follows the Repository pattern to abstract data sources
 */
class BookRepository {

    /**
     * TODO for Students (TP1 - Exercise 1):
     * Complete the book information for each book in the list below.
     * Add the following information for each book:
     * - isbn: Use a valid ISBN-13 format (e.g., "978-3-16-148410-0")
     * - nbPages: Add the actual number of pages
     *
     * Example:
     * Book(
     *     isbn = "978-0-13-468599-1",
     *     title = "Clean Code",
     *     nbPages = 464
     * )
     */
    private val booksList = listOf(
        Book(isbn = "123455327853453", title = "Clean Code", nbPages = 452),
        Book(isbn = "125455727277275", title = "The Pragmatic Programmer", nbPages = 375),
        Book(isbn = "14789355725237", title = "Design Patterns", nbPages = 340),
        Book(isbn = "52480257527373", title = "Refactoring", nbPages = 300),
        Book(isbn = "20148215164155", title = "Head First Design Patterns", nbPages = 550),
        Book(
            isbn = "9781491950357",
            title = "Learning Kotlin",
            nbPages = 350
        ),
        Book(
            isbn = "9780132350884",
            title = "Clean Architecture",
            nbPages = 432
        ),
        Book(
            isbn = "9781617293290",
            title = "Kotlin in Action",
            nbPages = 360
        ),
        Book(
            isbn = "9780321356680",
            title = "Effective Java",
            nbPages = 416
        ),
        Book(
            isbn = "9781492078005",
            title = "Android Programming",
            nbPages = 500
        )

    )

    /**
     * TODO for Students (TP1 - Exercise 2):
     * Add 5 more books to the list above.
     * Choose books related to Computer Science, Programming, or any topic you like.
     * Remember to include complete information (ISBN, title, nbPages).
     *
     * Tip: You can find ISBN numbers for books on:
     * - Google Books
     * - Amazon
     * - GoodReads
     */

    /**
     * Get all books from the repository
     * @return List of all books
     */
    fun getAllBooks(): List<Book> {
        return booksList
    }

    /**
     * Get a book by ISBN
     * @param isbn The ISBN of the book to find
     * @return The book if found, null otherwise
     */
    fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}
