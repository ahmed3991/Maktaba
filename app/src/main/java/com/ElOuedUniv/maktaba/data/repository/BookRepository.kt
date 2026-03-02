package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

/**
 * Repository for managing book data
 * This follows the Repository pattern to abstract data sources
 */
class BookRepository {

    fun getLongBooks(): List<Book> {
        // ترجع فقط الكتب التي عدد صفحاتها أكبر من 400
        return booksList.filter { it.nbPages > 400 }
    }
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
        Book(isbn = "978-0132350884", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0135957059", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0201633610", title = "Design Patterns", nbPages = 395),
        Book(isbn = "978-0134757599", title = "Refactoring", nbPages = 448),
        Book(isbn = "978-1492040033", title = "Head First Design Patterns", nbPages = 672),

        /**
         * حل التمرين الثاني (TP1 - Exercise 2):
         * إضافة 5 كتب جديدة متخصصة في علوم الحاسوب.
         */
        Book(isbn = "978-0262033848", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-0131103627", title = "The C Programming Language", nbPages = 272),
        Book(isbn = "978-0984782857", title = "Cracking the Coding Interview", nbPages = 687),
        Book(isbn = "978-0134685991", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-0137909100", title = "Code: The Hidden Language", nbPages = 464)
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
