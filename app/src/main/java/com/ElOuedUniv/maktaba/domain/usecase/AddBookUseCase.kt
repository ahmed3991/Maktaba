package com.ElOuedUniv.maktaba.domain.usecase
import android.net.Uri
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository
import javax.inject.Inject

class AddBookUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    operator fun invoke(book: Book, imageUri: Uri? = null) {
        bookRepository.addBook(book, imageUri)
}}
