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
            is AddBookUiAction.OnTitleChange -> updateFormState {
                it.copy(title = action.title, isSuccess = false)
            }

            is AddBookUiAction.OnIsbnChange -> updateFormState {
                it.copy(isbn = action.isbn, isSuccess = false)
            }

            is AddBookUiAction.OnPagesChange -> updateFormState {
                it.copy(nbPages = action.pages, isSuccess = false)
            }

            AddBookUiAction.OnAddClick -> addBook()
        }
    }

    private fun updateFormState(transform: (AddBookUiState) -> AddBookUiState) {
        _uiState.update(transform)
        validateInputs()
    }

    fun validateInputs(): Boolean {
        val currentState = _uiState.value
        val titleError = if (currentState.title.trim().isBlank()) {
            "Title cannot be empty"
        } else {
            null
        }
        val isbnError = when {
            currentState.isbn.isBlank() -> "ISBN must be exactly 13 digits"
            currentState.isbn.any { !it.isDigit() } || currentState.isbn.length != 13 ->
                "ISBN must be exactly 13 digits"
            else -> null
        }
        val pagesValue = currentState.nbPages.toIntOrNull()
        val pagesError = when {
            currentState.nbPages.isBlank() -> "Pages must be a positive number"
            pagesValue == null || pagesValue <= 0 -> "Pages must be a positive number"
            else -> null
        }

        val isFormValid = titleError == null && isbnError == null && pagesError == null

        _uiState.update {
            it.copy(
                isFormValid = isFormValid,
                titleError = titleError,
                isbnError = isbnError,
                pagesError = pagesError
            )
        }

        return isFormValid
    }

    private fun addBook() {
        if (!validateInputs()) return

        val currentState = _uiState.value
        val book = Book(
            isbn = currentState.isbn.trim(),
            title = currentState.title.trim(),
            nbPages = currentState.nbPages.toInt(),
            imageUrl = null
        )

        addBookUseCase(book)
        _uiState.update {
            it.copy(
                isSuccess = true,
                errorMessage = null
            )
        }
    }
}
