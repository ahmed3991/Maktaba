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
        Book(isbn = "978-0-13-539854-8", title = "Clean Code", nbPages = 673),
        Book(isbn = "978-0-13-595705-9", title = "The Pragmatic Programmer", nbPages = 321),
        Book(isbn = "978-0-20-171594-1", title = "Design Patterns Explained", nbPages = 334),
        Book(isbn = "978-0-13-306526-8", title = "Refactoring", nbPages = 464),
        Book(isbn = "978-1-49-207797-8", title = "Head First Design Patterns", nbPages = 672),
        Book(isbn = "978-0-46-507299-6", title = "The Design of Everyday Things", nbPages = 384),
        Book(isbn = "978-0-59-385278-1", title = "The Making of a Manager", nbPages = 336),
        Book(isbn = "978-1-11-961258-2", title = "Flutter For Dummies", nbPages = 384),
        Book(isbn = "978-0-26-229687-8", title = "Living with Complexity", nbPages = 308),
        Book(isbn = "978-1-29-206195-5", title = "Modern Operating Systems", nbPages = 1136)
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

    fun getLongBooks(): List<Book> {
        return booksList.filter { it.nbPages > 400 }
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
