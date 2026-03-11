package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

/**
 * Repository for managing book data
 * This follows the Repository pattern to abstract data sources
 */
class BookRepository {

    /**
     * Exercise 1 & 2: Completed book list with 10 books in total.
     */
    private val booksList = listOf(
        // Exercise 1: Completing the first 5 books
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-20-161622-4", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0-20-163361-0", title = "Design Patterns", nbPages = 395),
        Book(isbn = "978-0-20-148567-7", title = "Refactoring", nbPages = 448),
        Book(isbn = "978-0-59-600712-6", title = "Head First Design Patterns", nbPages = 694),

        // Exercise 2: Adding 5 more books
        Book(isbn = "978-0-26-203384-8", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-1-61-729494-5", title = "Kotlin in Action", nbPages = 360),
        Book(isbn = "978-1-49-197405-6", title = "Modern Android Development", nbPages = 380),
        Book(isbn = "978-0-13-419056-3", title = "The Art of Computer Programming", nbPages = 672),
        Book(isbn = "978-1-11-929961-5", title = "Database System Concepts", nbPages = 1376)
    )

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

    /**
     * Exercise 4.2 Challenge: Search books by title
     */
    fun searchBooksByTitle(query: String): List<Book> {
        return booksList.filter { it.title.contains(query, ignoreCase = true) }
    }
}
