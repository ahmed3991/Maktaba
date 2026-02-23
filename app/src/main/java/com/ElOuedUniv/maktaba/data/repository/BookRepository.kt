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
        Book(isbn = "", title = "Clean Code", nbPages = 0),
        Book(isbn = "", title = "The Pragmatic Programmer", nbPages = 0),
        Book(isbn = "", title = "Design Patterns", nbPages = 0),
        Book(isbn = "", title = "Refactoring", nbPages = 0),
        Book(isbn = "", title = "Head First Design Patterns", nbPages = 0)
    )
    private val booksList = listOf(
        Book(
            isbn = "978-0-13-235088-4",
            title = "Clean Code",
            nbPages = 464
        ),
        Book(
            isbn = "978-0-201-61622-4",
            title = "The Pragmatic Programmer",
            nbPages = 352
        ),
        Book(
            isbn = "978-0-596-52068-7",
            title = "Head First Design Patterns",
            nbPages = 694
        ),
        Book(
            isbn = "978-1-491-94708-5",
            title = "Kotlin in Action",
            nbPages = 360
        ),
        Book(
            isbn = "978-0-321-35668-0",
            title = "Effective Java",
            nbPages = 416
        )
    )
    /**
     * TODO for Students (TP1 - Exercise 2):
     * Add 5 more books to the list above.
     * Choose books related to Computer Science, Programming, or any topic you like.
     * Remember to include complete information (ISBN, title, nbPages).
     */
    class BookRepository {
        private val booksList = mutableListOf(
            Book("9780134685991", "Effective Java", 416),
            Book("9781491950357", "Learning Python", 1648),
            Book("9780262033848", "Introduction to Algorithms", 1312),
            Book("9780134494166", "Clean Architecture", 432),
            Book("9780131103627", "The C Programming Language", 288)
        )

        fun getAllBooks(): List<Book> {
            return booksList
        }

        fun getBookByIsbn(isbn: String): Book? {
            return booksList.find { it.isbn == isbn }
        }
    }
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
        fun searchBooksByTitle(query: String): List<Book> {
            return booksList.filter {
                it.title.contains(query, ignoreCase = true)
            }
        }
    }
    fun getLongBooks(): List<Book> {
        return booksList.filter { it.nbPages > 400 }
    }
}