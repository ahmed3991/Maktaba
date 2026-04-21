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
