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
        Book(isbn = "978-7837-7383", title = "Clean Code", nbPages = 436),
        Book(isbn = "978-73837-3883", title = "The Pragmatic Programmer", nbPages = 578),
        Book(isbn = "978-37827-3836", title = "Design Patterns", nbPages = 655),
        Book(isbn = "978-363423-7663", title = "Refactoring", nbPages = 564),
        Book(isbn = "978-76366-73565", title = "Head First Design Patterns", nbPages = 756),

        Book(isbn = "97822126796872212679688", title = "Développer une application Android", nbPages = 1312),
        Book(isbn = "9781074524982، 1074524985", title = "The Basics of Programming in Kotlin", nbPages = 432),
        Book(isbn = "9781074524982، 1074524985", title = "Android Programming", nbPages = 832),
        Book(isbn = "9781951442385، 1951442385", title = "Developing Android Apps with Jetpack Compose, Android Studio, and kotlin", nbPages = 960),
        Book(isbn = "9781789800883، 1789800889", title = "Android Programming with Kotlin for Beginners", nbPages = 256)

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
