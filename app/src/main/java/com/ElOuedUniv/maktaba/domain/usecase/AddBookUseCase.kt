package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository

/**
 * Use case for adding a new book.
 */
class AddBookUseCase(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(book: Book, localImageUri: String? = null) {
        bookRepository.addBook(book, localImageUri)
    }
}
