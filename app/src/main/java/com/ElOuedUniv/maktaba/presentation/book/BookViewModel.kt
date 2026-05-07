package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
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

    init {
        loadBooks()
    }

    fun loadBooks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            getBooksUseCase()
                .catch { e ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = e.message
                        )
                    }
                }
                .collect { bookList ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            books = bookList
                        )
                    }
                }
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

            BookUiAction.OnToggleGridColumns -> {
                _uiState.update { state ->
                    val next = when (state.gridColumns) {
                        1 -> 2
                        2 -> 3
                        else -> 1
                    }
                    state.copy(gridColumns = next)
                }
            }

            is BookUiAction.OnAddBookConfirm -> {
                val newBook = Book(
                    isbn = action.isbn,
                    title = action.title,
                    nbPages = action.nbPages,
                    imageUrl = null
                )

                viewModelScope.launch {
                    try {
                        addBookUseCase(newBook, null)

                        // 🔥 مهم: تحديث القائمة بعد الإضافة
                        loadBooks()

                    } catch (e: Exception) {
                        _uiState.update {
                            it.copy(errorMessage = e.message)
                        }
                    } finally {
                        _uiState.update {
                            it.copy(isAddingBook = false)
                        }
                    }
                }
            }
        }
    }
}
