package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository




class AddBookUseCase   (
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(book: Book) {

        bookRepository .addBook(book)

    }
}
