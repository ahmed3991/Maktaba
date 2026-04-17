package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<BookUiEvent>()
    val uiEvent: SharedFlow<BookUiEvent> = _uiEvent.asSharedFlow()

    private var loadBooksJob: Job? = null

    init {
        loadBooks()
    }

    private fun loadBooks() {
        loadBooksJob?.cancel()
        loadBooksJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            getBooksUseCase()
                .catch { error ->
                    val message = error.message ?: "Failed to load books"
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = message)
                    }
                    _uiEvent.emit(BookUiEvent.ShowSnackbar(message))
                }
                .collect { bookList ->
                    _uiState.update {
                        it.copy(
                            books = bookList,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    fun onAction(action: BookUiAction) {
        when (action) {
            BookUiAction.RefreshBooks -> loadBooks()
            BookUiAction.OnAddBookClick -> {
                _uiState.update { it.copy(isAddingBook = true) }
            }
            BookUiAction.OnDismissAddBook -> {
                _uiState.update { it.copy(isAddingBook = false) }
            }
            is BookUiAction.OnAddBookConfirm -> {
                addBook(action)
            }
        }
    }

    private fun addBook(action: BookUiAction.OnAddBookConfirm) {
        viewModelScope.launch {
            if (action.title.isBlank() || action.isbn.isBlank() || action.nbPages <= 0) {
                _uiEvent.emit(
                    BookUiEvent.ShowSnackbar("Please enter valid book information")
                )
                return@launch
            }

            addBookUseCase(
                Book(
                    title = action.title,
                    isbn = action.isbn,
                    nbPages = action.nbPages
                )
            )
            _uiState.update { it.copy(isAddingBook = false) }
            _uiEvent.emit(BookUiEvent.ShowSnackbar("Book added successfully"))
        }
    }
}

