package com.ElOuedUniv.maktaba.data.repository

import android.net.Uri
import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow


class BookRepositoryImpl : BookRepository {

    private val _booksList = mutableListOf<Book>()
    private val booksFlow = MutableStateFlow(_booksList.toList())

    override fun getAllBooks(): Flow<List<Book>> = booksFlow

    override suspend fun getBookByIsbn(isbn: String): Book? {
        return _booksList.find { it.isbn == isbn }
    }

    override suspend fun addBook(book: Book, imageUri: Uri?) {
        _booksList.add(book)
        booksFlow.value = _booksList.toList()
    }
}
