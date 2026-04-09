package com.ElOuedUniv.maktaba.data.repository


import com.ElOuedUniv.maktaba.data.model.Book

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val _booksList = mutableListOf(
        Book(isbn = "11111", title = "Clean Code", nbPages = 10),
        Book(isbn = "22222", title = "The Pragmatic Programmer", nbPages = 100),
        Book(isbn = "33333", title = "Design Patterns", nbPages = 0),
        Book(isbn = "44444", title = "Refactoring", nbPages = 0),
        Book(isbn = "55555", title = "Head First Design Patterns", nbPages = 0)
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1).apply {
        tryEmit(_booksList.toList())
    }

    override fun getAllBooks(): Flow<List<Book>> {
        return booksFlow
    }

    override fun getBookByIsbn(isbn: String): Book? {
        // البحث يتم داخل القائمة _booksList وليس الـ Flow
        return _booksList.find { it.isbn == isbn }
    }

    override suspend fun addBook(book: Book) {
        _booksList.add(book)
        // إرسال القائمة المحدثة عبر الـ Flow لكي تظهر في الشاشة
        booksFlow.emit(_booksList.toList())
    }

    override suspend fun getBooks(): List<Book> {
        // إرجاع نسخة من القائمة الحالية
        return _booksList.toList()
    }
}