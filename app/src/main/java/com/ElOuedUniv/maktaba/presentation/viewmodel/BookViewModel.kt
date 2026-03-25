package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<BookUiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getBooksUseCase().collectLatest { books ->
                _uiState.update {
                    it.copy(
                        books = books,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onAction(action: BookUiAction) {
        when (action) {
            BookUiAction.OnAddBookClick -> {
                _uiState.update { it.copy(isAddingBook = true) }
            }

            BookUiAction.OnDismissAddBook -> {
                _uiState.update { it.copy(isAddingBook = false) }
            }

            is BookUiAction.OnAddBookConfirm -> {
                addBook(
                    isbn = action.isbn,
                    title = action.title,
                    pages = action.pages
                )
            }
        }
    }

    private fun addBook(isbn: String, title: String, pages: String) {
        val nbPages = pages.toIntOrNull()

        if (isbn.isBlank() || title.isBlank() || nbPages == null) {
            viewModelScope.launch {
                _uiEvent.emit(BookUiEvent.ShowToast("Please fill all fields correctly"))
            }
            return
        }

        viewModelScope.launch {
            addBookUseCase(
                Book(
                    isbn = isbn,
                    title = title,
                    nbPages = nbPages
                )
            )
            _uiState.update { it.copy(isAddingBook = false) }
            _uiEvent.emit(BookUiEvent.ShowToast("Book added successfully"))
        }
    }

    fun getTotalPages(): Int {
        return uiState.value.books.sumOf { it.nbPages }
    }
}
