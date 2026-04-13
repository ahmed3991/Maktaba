package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.data.model.Book

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {


    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()


    init {
        loadBooks()
    }

    fun loadBooks() {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            getBooksUseCase().catch {
                _uiState.update { it.copy(isLoading = false) }
            }.collect { bookList ->
                _uiState.update {
                    it.copy(books = bookList, isLoading = false)
                }
            }
        }
    }
    /**
     * TODO: Exercise 3 - Handle UI Actions
     */
    fun onAction(action: BookUiAction) {
        when (action) {
            BookUiAction.RefreshBooks -> refreshBooks()
            BookUiAction.OnAddBookClick -> {
                // TODO: Set isAddingBook = true in your uiState
                _uiState.update { it.copy(isAddingBook = true) }
            }
            BookUiAction.OnDismissAddBook -> {
                // TODO: Set isAddingBook = false
                _uiState.update { it.copy(isAddingBook = false) }
            }
            is BookUiAction.OnAddBookConfirm -> {
                // TODO: Call AddBookUseCase and hide dialog
                viewModelScope.launch {
                    val newBook = Book(
                        title = action.title,
                        isbn = action.isbn,
                        nbPages = action.nbPages
                    )

                    _uiState.update { it.copy(isAddingBook = false) }
                }
            }
        }
    }

    fun refreshBooks() {
        loadBooks()
    }
}

