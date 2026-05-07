package com.ElOuedUniv.maktaba.presentation.book.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBookByIsbnUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BookDetailViewModel(private val getBookByIsbnUseCase: GetBookByIsbnUseCase ) : ViewModel() {

    private val _book = MutableStateFlow<Book?>(null)
    val book: StateFlow<Book?> = _book

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadBook(isbn: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val result = getBookByIsbnUseCase(isbn)
                _book.value = result

                if (result == null) {
                    _error.value = "Book not found"
                }

            } catch (e: Exception) {
                _error.value = e.message
            }

            _loading.value = false
        }
    }
}