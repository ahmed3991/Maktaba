package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.delay
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(): BookRepository {

    private val _booksList = mutableListOf(
        Book(isbn = "11111", title = "Clean Code", nbPages = 10),
        Book(isbn = "22222", title = "The Pragmatic Programmer", nbPages = 0),
        Book(isbn = "33333", title = "Design Patterns", nbPages = 0),
        Book(isbn = "44444", title = "Refactoring", nbPages = 0),
        Book(isbn = "55555", title = "Head First Design Patterns", nbPages = 0)
    )

    private val booksFlow = MutableStateFlow(_booksList.toList())

    override fun getAllBooks(): Flow<List<Book>> = flow {
        delay(1000) // Simulate loading
        emit(booksFlow.value)
    }

    override fun getBookByIsbn(isbn: String): Book? = _booksList.find { it.isbn == isbn }

    override fun addBook(book: Book) {
        _booksList.add(book)
        booksFlow.value = _booksList.toList()
    }
}