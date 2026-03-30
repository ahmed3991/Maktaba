package com.ElOuedUniv.maktaba.presentation.book

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.repository.BookRepository
import com.ElOuedUniv.maktaba.data.repository.BookRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookViewModel(private val context: Context) : ViewModel() {

    private val repository: BookRepository = BookRepositoryImpl(context)

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    init {
        loadBooks()
    }

    private fun loadBooks() {
        _uiState.update {
            it.copy(books = repository.getAllBooks())
        }
    }

    fun onAction(action: BookUiAction) {
        when (action) {

            is BookUiAction.OnSearchChange -> {
                _uiState.update { it.copy(searchQuery = action.query) }
            }

            BookUiAction.OnAddBookClick -> {
                _uiState.update { it.copy(isAddingBook = true) }
            }

            BookUiAction.OnDismissAddBook -> {
                _uiState.update { it.copy(isAddingBook = false) }
            }

            is BookUiAction.OnAddBookConfirm -> {
                viewModelScope.launch {
                    repository.addBook(action.book)
                    _uiState.update {
                        it.copy(
                            books = repository.getAllBooks(),
                            isAddingBook = false
                        )
                    }
                }
            }
        }
    }

    fun getBooks(): List<Book> {
        return _uiState.value.books
    }
}