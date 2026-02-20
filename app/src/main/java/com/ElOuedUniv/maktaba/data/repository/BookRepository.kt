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
        Book(isbn = "978-0-13-235088-4", title = "Clean Code",nbPages = 464),
        Book(isbn = "978-0-13-595705-9", title = "The Pragmatic Programmer", nbPages =352),
        Book(isbn = "978-0-20-163361-0", title = "Design Patterns", nbPages = 395),
        Book(isbn = "978-0-13-475759-9", title = "Refactoring", nbPages = 448),
        Book(isbn = "978-0-59-600712-6", title = "Head First Design Patterns", nbPages = 694),
        //اضافة الكتب 5
        Book(isbn = "978-9-99-661234-3", title = "أول مرة أتدبر القرآن", nbPages = 361),
        Book(isbn = "978-9-92-180923-7", title = "رسائل من النبي", nbPages = 360),
        Book(isbn = "978-9-77-835278-8", title = "إن ربي لطيف", nbPages = 147),
        Book(isbn = "978-1-59-327928-8", title = "Pyton Crash Course", nbPages = 544),
        Book(isbn = "978-0-73-561967-8", title = "Code Complete", nbPages = 960)
    )
    //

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
    //دالة ترجع الكتب الي اكبر من 400صفحة
    fun getLongBooks(): List<Book> {
        return booksList.filter { it.nbPages > 400 }
    }
}