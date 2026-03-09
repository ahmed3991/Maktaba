package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository
import com.ElOuedUniv.maktaba.data.repository.BookRepositoryImpl

class BookViewModel : ViewModel() {

    // ربط المستودع
    private val repository: BookRepository = BookRepositoryImpl()

    // دالة لإرجاع الكتب
    fun getBooks(): List<Book> {
        return repository.getAllBooks()
    }
}