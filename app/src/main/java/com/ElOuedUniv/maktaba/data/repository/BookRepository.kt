package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow

/**
 * Repository contract for books.
 */
interface BookRepository {
    fun getAllBooks(): Flow<List<Book>>
    fun getBookByIsbn(isbn: String): Book?
    suspend fun addBook(book: Book, localImageUri: String? = null)
}
