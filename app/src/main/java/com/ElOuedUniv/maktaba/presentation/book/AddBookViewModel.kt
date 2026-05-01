package com.ElOuedUniv.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.ElOuedUniv.maktaba.domain.usecase.GetCategoriesUseCase
import javax.inject.Inject

@HiltViewModel
class AddBookViewModel @Inject constructor(
    private val addBookUseCase: AddBookUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddBookUiState())
    val uiState: StateFlow<AddBookUiState> = _uiState.asStateFlow()

    private val _categories = MutableStateFlow<List<com.ElOuedUniv.maktaba.data.model.Category>>(emptyList())
    val categories: StateFlow<List<com.ElOuedUniv.maktaba.data.model.Category>> = _categories.asStateFlow()

    init {
        viewModelScope.launch {
            _categories.value = getCategoriesUseCase()
        }
    }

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
                _uiState.update { it.copy(pages = action.pages) }
                validateInputs()
            }
            is AddBookUiAction.OnCategoryChange -> {
                _uiState.update { it.copy(categoryId = action.categoryId) }
                validateInputs()
            }
            is AddBookUiAction.OnCoverImageSelected -> {
                _uiState.update { it.copy(imageUrl = action.imageUrl) }
            }
            AddBookUiAction.OnConfirmClick -> {
                if (_uiState.value.isFormValid) {
                    addBook()
                }
            }
        }
    }

    private fun validateInputs() {
        val title = _uiState.value.title
        val isbn = _uiState.value.isbn
        val pages = _uiState.value.pages

        val titleError = if (title.isBlank()) "Title cannot be empty" else null
        val isbnError = if (isbn.length != 13 || !isbn.all { it.isDigit() }) "ISBN must be exactly 13 digits" else null
        val pagesError = if (pages.isNotBlank() && (pages.toIntOrNull() == null || pages.toInt() <= 0)) "Pages must be a positive number" else null

        // Only valid if title not empty, ISBN exactly 13, and if pages is provided it's > 0 (if pages is required, we can force it, but let's assume it is a positive number if entered or we force entry).
        // Requirement: Pages must be a positive number.
        val pagesHasValueButError = pagesError != null
        val pagesIsEmpty = pages.isBlank()
        val finalPagesError = if (pagesIsEmpty) "Pages must be a positive number" else pagesError

        val categoryId = _uiState.value.categoryId
        val categoryError = if (categoryId == null && _categories.value.isNotEmpty()) "Please select a category" else null

        val isFormValid = titleError == null && isbnError == null && finalPagesError == null && categoryError == null

        _uiState.update {
            it.copy(
                titleError = titleError,
                isbnError = isbnError,
                pagesError = finalPagesError,
                isFormValid = isFormValid
            )
        }
    }

    private fun addBook() {
        val state = _uiState.value
        viewModelScope.launch {
            try {
                val newBook = Book(
                    isbn = state.isbn,
                    title = state.title,
                    nbPages = state.pages.toIntOrNull() ?: 0,
                    imageUrl = state.imageUrl,
                    categoryId = state.categoryId
                )
                addBookUseCase(newBook)
                _uiState.update { it.copy(isSuccess = true) }
            } catch (e: Exception) {
                // handle error silently for now
            }
        }
    }
}
