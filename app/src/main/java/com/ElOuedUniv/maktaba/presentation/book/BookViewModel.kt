package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.presentation.book.BookUiState
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject



@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    init { loadBooks() }

    fun loadBooks() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            getBooksUseCase().catch { e ->
                _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = e.message)
            }.collect { books ->
                _uiState.value = _uiState.value.copy(books = books, isLoading = false)
            }
        }
    }

    fun onAction(action: BookUiAction) {
        when(action) {
            BookUiAction.RefreshBooks -> loadBooks()
            BookUiAction.OnAddBookClick -> _uiState.value = _uiState.value.copy(isAddingBook = true)
            BookUiAction.OnDismissAddBook -> _uiState.value = _uiState.value.copy(isAddingBook = false)
            is BookUiAction.OnAddBookConfirm -> {
                viewModelScope.launch {
                    addBookUseCase(Book(isbn = action.isbn, title = action.title, nbPages = action.nbPages))
                    _uiState.value = _uiState.value.copy(isAddingBook = false)
                }
            }
        }
    }
}