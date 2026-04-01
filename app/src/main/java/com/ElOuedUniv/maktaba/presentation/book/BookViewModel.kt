package com.ElOuedUniv.maktaba.presentation.book

import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase,
) : ViewModel() {

    init {
        loadBooks()
    }
    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<BookUiEvent>()
    val uiEvent: SharedFlow<BookUiEvent> = _uiEvent.asSharedFlow()
    private fun loadBooks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                getBooksUseCase().collect { books ->
                    _uiState.update { it.copy(books = books, isLoading = false) }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Unknown error"
                    )
                }
                sendEvent(BookUiEvent.ShowSnackbar("Failed to load books"))
            }
        }
    }
    private fun addBook(title: String, isbn: String, nbPages: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isAddingBook = false, isLoading = true) }
            try {
                val newBook = Book(
                    title = title,
                    isbn = isbn,
                    nbPages = nbPages
                )
                addBookUseCase(newBook)
                loadBooks()
                sendEvent(BookUiEvent.ShowSnackbar("Book added successfully"))
            } catch (e: Exception) {
                sendEvent(BookUiEvent.ShowSnackbar("Failed to add book"))
                _uiState.update { it.copy(isAddingBook = false) }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun sendEvent(event: BookUiEvent) {
        viewModelScope.launch {
            _uiEvent.emit(event)
        }
    }


    fun onAction(action: BookUiAction) {
        when (action) {
            BookUiAction.RefreshBooks -> {
                loadBooks()
            }
            BookUiAction.OnAddBookClick -> {
                _uiState.update { it.copy(isAddingBook = true) }
            }
            BookUiAction.OnDismissAddBook -> {
                _uiState.update { it.copy(isAddingBook = false) }
            }
            is BookUiAction.OnAddBookConfirm -> {
                addBook(action.title, action.isbn, action.nbPages)
            }
        }
    }
    fun refreshBooks() {
        loadBooks()
    }

}
