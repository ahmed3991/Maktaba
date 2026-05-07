package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository
import javax.inject.Inject

class AddBookUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {

    suspend operator fun invoke(
        book: Book,
        coverImageBytes: ByteArray? = null,
        coverImageExtension: String? = null
    ) {
        bookRepository.addBook(
            book = book,
            coverImageBytes = coverImageBytes,
            coverImageExtension = coverImageExtension
        )
    }
}
