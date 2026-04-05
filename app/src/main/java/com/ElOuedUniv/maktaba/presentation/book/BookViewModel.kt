package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import com.ElOuedUniv.maktaba.presentation.book.BookUiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.update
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
    val uiEvent = _uiEvent

    init {
        loadBooks()
    }

    fun loadBooks() {
        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true) }

            getBooksUseCase()
                .catch {
                    _uiState.update { it.copy(isLoading = false) }
                }
                .collect { bookList ->

                    _uiState.update {
                        it.copy(
                            books = bookList,
                            isLoading = false
                        )
                    }
                }
        }
    }

    fun onAction(action: BookUiAction) {
        when (action) {

            BookUiAction.RefreshBooks -> refreshBooks()

            BookUiAction.OnAddBookClick -> {
                _uiState.update {
                    it.copy(isAddingBook = true)
                }
            }

            BookUiAction.OnDismissAddBook -> {
                _uiState.update {
                    it.copy(isAddingBook = false)
                }
            }

            is BookUiAction.OnAddBookConfirm -> {
                viewModelScope.launch {

                    // هذا مهم لربط
                     addBookUseCase(action.book)

                    _uiState.update {
                        it.copy(isAddingBook = false)
                    }

                    _uiEvent.emit(
                        BookUiEvent.ShowToast("Book added successfully")
                    )
                }
            }
        }
    }

    fun refreshBooks() {
        loadBooks()
    }
}