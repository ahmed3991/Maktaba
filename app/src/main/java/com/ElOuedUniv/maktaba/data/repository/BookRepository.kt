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
        Book(isbn = "978-9-17-699426-9", title = "Clean Code", nbPages = 120),
    Book(isbn = "978-2-32-201722-5", title = "The Pragmatic Programmer", nbPages = 540),
    Book(isbn = "978-0-59-600712-6", title = "Design Patterns", nbPages = 638),
    Book(isbn = "978-0-59-600874-1", title = "Refactoring", nbPages = 220),
    Book(isbn = "978-0-59-600712-6", title = "Head First Design Patterns", nbPages = 638),
            Book(isbn = "9780470068229", title = "Learning Python", nbPages = 570),
    Book(isbn = "9780132778046", title = "Effective Java", nbPages =384 ),
    Book(isbn = "9780137645794", title = "Android Programming Big Nerd Ranch", nbPages = 688),
    Book(isbn = "9781965764282", title = "Jetpack Compose book", nbPages =758 ),
    Book(isbn = "9781484244678", title = "Android development book", nbPages = 508),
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
