package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.update
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase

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

     private fun loadBooks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
                getBooksUseCase().catch {
                    _uiState.update { it.copy(isLoading = false) }
                }.collect { bookList ->
                    _uiState.update {
                        it.copy(
                            books = bookList,
                            isLoading = false
                        )
                    }
                }

        }

    }
    fun refreshBooks() {
        loadBooks()
    }

    /**
     * TODO: Exercise 3 - Handle UI Actions
     */
    fun onAction(action: BookUiAction) {
        when (action) {
            BookUiAction.RefreshBooks -> refreshBooks()
            BookUiAction.OnAddBookClick -> {
                _uiState.update { it.copy(isAddingBook = true) }
                // TODO: Set isAddingBook = true in your uiState
            }
            BookUiAction.OnDismissAddBook -> {
                _uiState.update { it.copy(isAddingBook = false)}
                // TODO: Set isAddingBook = false
            }
            is BookUiAction.OnAddBookConfirm -> {
                    viewModelScope.launch {
                        val book = Book(
                            title = action.title,
                            isbn = action.isbn,
                            nbPages = action.nbPages
                        )
                        addBookUseCase(book)
                        _uiState.update { it.copy(isAddingBook = false) }
                        refreshBooks()
                    }
            }
                // TODO: Call AddBookUseCase and hide dialog
            }
        }
    }




