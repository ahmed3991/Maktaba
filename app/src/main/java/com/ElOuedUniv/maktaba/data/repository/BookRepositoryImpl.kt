package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.local.LocalMaktabaSeeds
import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * In-memory implementation of BookRepository.
 */
class BookRepositoryImpl : BookRepository {

    private val booksList = LocalMaktabaSeeds.books().toMutableList()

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

    override suspend fun addBook(book: Book, localImageUri: String?) {
        booksList.add(book.copy(imageUrl = localImageUri ?: book.imageUrl))
        booksFlow.emit(booksList.toList())
    }
}
