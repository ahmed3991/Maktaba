package com.ElOuedUniv.maktaba.presentation.book.add

import androidx.lifecycle.ViewModel
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class AddBookViewModel @Inject constructor(
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddBookUiState())
    val uiState = _uiState.asStateFlow()

    fun onAction(action: AddBookUiAction) {
        when (action) {
            is AddBookUiAction.OnTitleChange -> {
                _uiState.update { it.copy(title = action.title) }
                validateInputs()
            }

            is AddBookUiAction.OnIsbnChange -> {
                // نمنع إدخال غير الأرقام ونحدد الطول بـ 13
                val filteredIsbn = action.isbn.filter { it.isDigit() }.take(13)
                _uiState.update { it.copy(isbn = filteredIsbn) }
                validateInputs()
            }

            is AddBookUiAction.OnPagesChange -> {
                val filteredPages = action.pages.filter { it.isDigit() }
                _uiState.update { it.copy(pages = filteredPages) }
                validateInputs()
            }

            AddBookUiAction.OnAddClick -> {
                if (_uiState.value.isFormValid) {
                    val state = _uiState.value
                    val book = Book(
                        title = state.title,
                        isbn = state.isbn,
                        nbPages = state.pages.toIntOrNull() ?: 0,
                        imageUrl = "https://covers.openlibrary.org/b/isbn/${state.isbn}-M.jpg"
                    )
                    addBookUseCase(book)
                }
            }
        }
    }

    private fun validateInputs() {
        val state = _uiState.value
        
        val titleError = if (state.title.isBlank()) "Title cannot be empty" else null
        val isbnError = if (state.isbn.length != 13) "ISBN must be exactly 13 digits" else null
        val pagesError = if ((state.pages.toIntOrNull() ?: 0) <= 0) "Pages must be a positive number" else null

        _uiState.update {
            it.copy(
                titleError = titleError,
                isbnError = isbnError,
                pagesError = pagesError,
                isFormValid = titleError == null && isbnError == null && pagesError == null
            )
        }
    }
}