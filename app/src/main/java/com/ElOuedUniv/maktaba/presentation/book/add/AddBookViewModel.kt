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
                _uiState.update { it.copy(isbn = action.isbn) }
                validateInputs()
            }
            is AddBookUiAction.OnPagesChange -> {
                _uiState.update { it.copy(nbPages = action.pages) }
                validateInputs()
            }
            is AddBookUiAction.OnImageSelected -> {
                _uiState.update { it.copy(imageUrl = action.imageUrl) }
            }
            AddBookUiAction.OnAddClick -> {
                if (validateInputs()) {
                    addBook()
                }
            }
        }
    }

    /**
     * Validates all input fields according to the rules:
     * - Title: cannot be empty
     * - ISBN: must be exactly 13 digits
     * - Pages: must be a positive number
     */
    private fun validateInputs(): Boolean {
        val currentState = _uiState.value
        var isValid = true
        
        // Validate Title
        val titleError = if (currentState.title.isEmpty()) {
            "Title cannot be empty"
        } else {
            null
        }
        if (titleError != null) isValid = false
        
        // Validate ISBN (must be exactly 13 digits)
        val isbnError = if (currentState.isbn.isEmpty()) {
            "ISBN cannot be empty"
        } else if (currentState.isbn.length != 13 || !currentState.isbn.all { it.isDigit() }) {
            "ISBN must be exactly 13 digits"
        } else {
            null
        }
        if (isbnError != null) isValid = false
        
        // Validate Pages (must be a positive number)
        val pagesError = if (currentState.nbPages.isEmpty()) {
            "Pages cannot be empty"
        } else {
            val pages = currentState.nbPages.toIntOrNull()
            if (pages == null || pages <= 0) {
                "Pages must be a positive number"
            } else {
                null
            }
        }
        if (pagesError != null) isValid = false
        
        // Update state with validation results
        _uiState.update {
            it.copy(
                isFormValid = isValid,
                titleError = titleError,
                isbnError = isbnError,
                pagesError = pagesError
            )
        }
        
        return isValid
    }

    private fun addBook() {
        val currentState = _uiState.value
        val book = Book(
            isbn = currentState.isbn,
            title = currentState.title,
            nbPages = currentState.nbPages.toIntOrNull() ?: 0,
            imageUrl = currentState.imageUrl
        )
        addBookUseCase(book)
        _uiState.update { it.copy(isSuccess = true) }
    }
}
