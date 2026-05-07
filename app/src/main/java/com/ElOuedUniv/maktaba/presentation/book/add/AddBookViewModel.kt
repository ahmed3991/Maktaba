package com.ElOuedUniv.maktaba.presentation.book.add

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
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
                _uiState.update { it.copy(imageUri = action.uri) }
                validateInputs()
            }
            AddBookUiAction.OnAddClick -> {
                if (_uiState.value.isFormValid) {
                    addBook()
                }
            }
        }
    }

    private fun validateInputs() {
        val state = _uiState.value


        val titleError = if (state.title.isBlank()) "Title cannot be empty" else null


        val isbnError = when {
            state.isbn.isBlank() -> "ISBN cannot be empty"
            state.isbn.length != 13 -> "ISBN must be 13 digits"
            state.isbn.any { !it.isDigit() } -> "ISBN must contain digits only"
            else -> null
        }


        val pagesInt = state.nbPages.toIntOrNull()
        val pagesError = when {
            state.nbPages.isBlank() -> "Pages cannot be empty"
            pagesInt == null -> "Pages must be a number"
            pagesInt <= 0 -> "Pages must be positive"
            else -> null
        }

        _uiState.update {
            it.copy(
                titleError = titleError,
                isbnError = isbnError,
                nbPagesError = pagesError,
                isFormValid = titleError == null && isbnError == null && pagesError == null
            )
        }
    }

    private fun addBook() {
        val state = _uiState.value
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        val book = Book(
            isbn = state.isbn,
            title = state.title,
            nbPages = state.nbPages.toIntOrNull() ?: 0,
            imageUrl = null
        )

        viewModelScope.launch {
            try {
                addBookUseCase(book, state.imageUri)
                _uiState.update { it.copy(isSuccess = true, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Failed to add book: ${e.localizedMessage}"
                    )
                }
            }
        }
    }
}