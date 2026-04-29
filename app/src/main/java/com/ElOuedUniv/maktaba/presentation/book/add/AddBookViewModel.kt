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
                if (action.isbn.length <= 13 && action.isbn.all { it.isDigit() }) {
                    _uiState.update { it.copy(isbn = action.isbn) }
                    validateInputs()
                }
            }
            is AddBookUiAction.OnPagesChange -> {
                if (action.pages.all { it.isDigit() }) {
                    _uiState.update { it.copy(nbPages = action.pages) }
                    validateInputs()
                }
            }
            AddBookUiAction.OnAddClick -> {
                addBook()
            }
        }
    }

    private fun validateInputs() {
        val currentState = _uiState.value
        val isTitleValid = currentState.title.isNotBlank()
        val isIsbnValid = currentState.isbn.length == 13
        val isPagesValid = (currentState.nbPages.toIntOrNull() ?: 0) > 0

        _uiState.update {
            it.copy(
                isFormValid = isTitleValid && isIsbnValid && isPagesValid,
                titleError = if (isTitleValid || currentState.title.isEmpty()) null else "Title cannot be empty",
                isbnError = if (isIsbnValid || currentState.isbn.isEmpty()) null else "ISBN must be 13 digits",
                pagesError = if (isPagesValid || currentState.nbPages.isEmpty()) null else "Pages must be a positive number"
            )
        }
    }

    private fun addBook() {
        val currentState = _uiState.value
        val book = Book(
            isbn = currentState.isbn,
            title = currentState.title,
            nbPages = currentState.nbPages.toIntOrNull() ?: 0,
            imageUrl = null
        )
        addBookUseCase(book)
        _uiState.update { it.copy(isSuccess = true) }
    }
}
