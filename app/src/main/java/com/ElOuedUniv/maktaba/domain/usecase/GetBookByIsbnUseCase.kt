package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository
import javax.inject.Inject

class GetBookByIsbnUseCase @Inject constructor(
    private val repository: BookRepository
) {
    suspend operator fun invoke(isbn: String): Book? {
        return repository.getBookByIsbn(isbn)
    }
}