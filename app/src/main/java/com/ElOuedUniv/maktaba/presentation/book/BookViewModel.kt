package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<BookUiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    private var loadBooksJob: Job? = null

    init {
        loadBooks()
    }

    fun loadBooks() {
        loadBooksJob?.cancel()
        loadBooksJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }
            getBooksUseCase()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Failed to load books"
                        )
                    }
                    _uiEvent.emit(
                        BookUiEvent.ShowSnackbar(
                            throwable.message ?: "Failed to load books"
                        )
                    )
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
            BookUiAction.RefreshBooks -> refreshBooks()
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

    private fun addBook(title: String, isbn: String, nbPages: Int) {
        val normalizedTitle = title.trim()
        if (normalizedTitle.isEmpty()) {
            viewModelScope.launch {
                _uiEvent.emit(BookUiEvent.ShowSnackbar("Title is required"))
            }
            return
        }

        val normalizedIsbn = isbn.trim().ifEmpty {
            "generated-${System.currentTimeMillis()}"
        }

        val newBook = Book(
            isbn = normalizedIsbn,
            title = normalizedTitle,
            nbPages = nbPages.coerceAtLeast(0)
        )

        addBookUseCase(newBook)
        _uiState.update { it.copy(isAddingBook = false) }

        viewModelScope.launch {
            _uiEvent.emit(BookUiEvent.ShowSnackbar("Book added successfully"))
        }
    }
}
