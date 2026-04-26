package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.repository.BookRepository
import javax.inject.Inject

class GetBookByIsbnUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(isbn: String) = bookRepository.getBookByIsbn(isbn)
}
