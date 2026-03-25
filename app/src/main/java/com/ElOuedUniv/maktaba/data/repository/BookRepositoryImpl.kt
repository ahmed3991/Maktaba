package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * In-memory implementation of BookRepository.
 */
class BookRepositoryImpl : BookRepository {

    private val booksList = mutableListOf(
        Book(isbn = "978-0-13-235088-4", title = "Clean Code", nbPages = 464, imageUrl = "cover://clean-code"),
        Book(isbn = "978-0-13-595705-9", title = "The Pragmatic Programmer", nbPages = 352, imageUrl = "cover://pragmatic-programmer"),
        Book(isbn = "978-0-321-70069-8", title = "Design Patterns", nbPages = 416, imageUrl = "cover://design-patterns"),
        Book(isbn = "978-0-13-475759-9", title = "Refactoring", nbPages = 448, imageUrl = "cover://refactoring"),
        Book(isbn = "978-1-4920-7800-5", title = "Head First Design Patterns", nbPages = 669, imageUrl = "cover://head-first-design-patterns"),
        Book(isbn = "978-0-262-03384-8", title = "Introduction to Algorithms", nbPages = 1312, imageUrl = "cover://algorithms"),
        Book(isbn = "978-0-13-468599-1", title = "Effective Java", nbPages = 416, imageUrl = "cover://effective-java"),
        Book(isbn = "978-1-61729-329-0", title = "Kotlin in Action", nbPages = 360, imageUrl = "cover://kotlin-in-action"),
        Book(isbn = "978-0-13-470605-4", title = "Android Programming: The Big Nerd Ranch Guide", nbPages = 695, imageUrl = "cover://android-programming"),
        Book(isbn = "978-0-07-802215-9", title = "Database System Concepts", nbPages = 1376, imageUrl = "cover://database-system-concepts")
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1)

    init {
        booksFlow.tryEmit(booksList.toList())
    }

    override fun getAllBooks(): Flow<List<Book>> {
        return booksFlow.asSharedFlow()
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }

    override suspend fun addBook(book: Book) {
        booksList.add(book)
        booksFlow.emit(booksList.toList())
    }
}
