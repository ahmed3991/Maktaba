package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val _booksList = mutableListOf<Book>(
        Book(isbn = "9780132764094", title = "Clean Code", nbPages = 496),
        Book(isbn = "9782322017225", title = "The Pragmatic Programmer", nbPages = 540),
        Book(isbn = "9781484236215", title = "Design Patterns", nbPages = 270),
        Book(isbn = "9780596008741", title = "Refactoring", nbPages = 220),
        Book(isbn = "9781633438538", title = "Grokking Algorithms", nbPages = 320),
        Book(isbn = "9781491996669", title = "Head First Kotlin", nbPages = 638),
        Book(isbn = "9798421746188", title = "Computer Science Foundations Quiz Book", nbPages = 320),
        Book(isbn = "9780134171500", title = "Android Programming", nbPages = 600),
        Book(isbn = "9783031346194", title = "Machine Intelligence and Emerging Technologies", nbPages = 571),
        Book(isbn = "9780596007126", title = "Head First Design Patterns", nbPages = 638)
    )

    private val _booksFlow = MutableStateFlow<List<Book>>(_booksList.toList())

    override fun getAllBooks(): Flow<List<Book>> = _booksFlow.asStateFlow()
        .onStart { 
            delay(1000) // Simulate initial load delay
        }

    override fun getBookByIsbn(isbn: String): Book? {
        return _booksList.find { it.isbn == isbn }
    }

    override suspend fun addBook(book: Book) {
        _booksList.add(book)
        _booksFlow.value = _booksList.toList()
    }
}
