package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

/**
 * Repository for managing book data
 * This follows the Repository pattern to abstract data sources
 */
class BookRepository {

    /**
     * List of books
     */
    private val booksList = listOf(
        Book("978-0-13-235088-4", "Clean Code", 464),
        Book("978-0-201-61622-4", "The Pragmatic Programmer", 352),
        Book("978-0-13-110362-7", "The C Programming Language", 272),
        Book("978-0-596-52068-7", "Head First Design Patterns", 694),
        Book("978-1-61372-002-0", "Kotlin in Action", 360),
        Book("978-0-262-03384-8", "Introduction to Algorithms", 1312),
        Book("978-0-13-468599-1", "Effective Java", 416),
        Book("978-0-596-00027-1", "Learning SQL", 338),
        Book("978-1-491-94600-8", "Android Programming: The Big Nerd Ranch Guide", 624),
        Book("978-1-59327-584-6", "Automate the Boring Stuff with Python", 592),
        // الكتب الجديدة التي أضفتها
        Book("978-1-4842219633", "Pro Android with Kotlin", 680),
        Book("978-1-491-94756-2", "Android Apprentice", 420),
        Book("978-1-4842205930", "Mastering Kotlin", 550),
        Book("978-1-491-94664-0", "Functional Programming in Kotlin", 360),
        Book("978-1-491-98577-0", "Kotlin Programming: The Big Nerd Ranch Guide", 390)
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
}