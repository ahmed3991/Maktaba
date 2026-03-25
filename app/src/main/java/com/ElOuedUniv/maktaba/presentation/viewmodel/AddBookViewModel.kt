package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class AddBookViewModel @Inject constructor(
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddBookUiState())
    val uiState: StateFlow<AddBookUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<AddBookUiEvent>()
    val uiEvent: SharedFlow<AddBookUiEvent> = _uiEvent.asSharedFlow()

    fun onAction(action: AddBookUiAction) {
        when (action) {
            is AddBookUiAction.OnTitleChanged -> {
                _uiState.update { current ->
                    validateInputs(current.copy(title = action.value))
                }
            }

            is AddBookUiAction.OnIsbnChanged -> {
                _uiState.update { current ->
                    validateInputs(current.copy(isbn = action.value.filter { it.isDigit() }))
                }
            }

            is AddBookUiAction.OnPagesChanged -> {
                _uiState.update { current ->
                    validateInputs(current.copy(pages = action.value.filter { it.isDigit() }))
                }
            }

            AddBookUiAction.OnCoverClick -> {
                _uiState.update { current ->
                    current.copy(imageUrl = current.imageUrl ?: "placeholder://cover")
                }
            }

            AddBookUiAction.OnConfirmClick -> {
                saveBook()
            }

            AddBookUiAction.OnCancelClick -> {
                viewModelScope.launch {
                    _uiEvent.emit(AddBookUiEvent.NavigateBack)
                }
            }
        }
    }

    private fun saveBook() {
        val current = validateInputs(_uiState.value)
        _uiState.value = current
        if (!current.isFormValid) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            addBookUseCase(
                Book(
                    isbn = current.isbn,
                    title = current.title.trim(),
                    nbPages = current.pages.toInt(),
                    imageUrl = current.imageUrl
                )
            )
            _uiState.update { it.copy(isSaving = false) }
            _uiEvent.emit(AddBookUiEvent.BookSaved)
        }
    }

    private fun validateInputs(state: AddBookUiState): AddBookUiState {
        val titleError = if (state.title.trim().isEmpty()) "Title cannot be empty" else null
        val isbnError = if (state.isbn.length != 13) "ISBN must be exactly 13 digits" else null
        val pagesValue = state.pages.toIntOrNull()
        val pagesError = if (pagesValue == null || pagesValue <= 0) "Pages must be a positive number" else null

        return state.copy(
            titleError = titleError,
            isbnError = isbnError,
            pagesError = pagesError,
            isFormValid = titleError == null && isbnError == null && pagesError == null
        )
    }
}
