package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository

/**
 * Use Case for getting books
 * This follows the Clean Architecture principle of separating business logic
 */
class GetBooksUseCase(
    private val bookRepository: BookRepository
) {
    /**
     * Exercise 4.3: Added logic to filter only books with more than 300 pages
     * * @return List of books from the repository
     */
    operator fun invoke(): List<Book> {
        // نأتي بكل الكتب من الـ Repository ثم نطبق فلترة (Business Logic)
        return bookRepository.getAllBooks().filter { it.nbPages > 300 }
    }
}
