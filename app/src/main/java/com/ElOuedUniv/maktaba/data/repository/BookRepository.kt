package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    
    fun getAllBooks(): Flow<List<Book>>
    
    fun getBookByIsbn(isbn: String): Book?

    fun addBook(book: Book)

    fun searchBooksByTitle(query: String): List<Book>

    fun getLongBooks(): List<Book>
}
