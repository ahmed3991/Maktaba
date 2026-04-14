package com.ElOuedUniv.maktaba.presentation.book.add

import androidx.lifecycle.ViewModel
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.AddBookUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class AddBookViewModel @Inject constructor(
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddBookUiState())
    val uiState = _uiState.asStateFlow()

    private fun validate(state: AddBookUiState): Boolean {
        return state.title.isNotBlank() &&
                state.isbn.length == 13 &&
                state.pages.toIntOrNull()?.let { it > 0 } == true
    }

    fun onAction(action: AddBookUiAction) {
        when (action) {

            is AddBookUiAction.OnTitleChange -> {
                val newState = _uiState.value.copy(title = action.title)
                _uiState.value = newState.copy(isFormValid = validate(newState))
            }

            is AddBookUiAction.OnIsbnChange -> {
                val newState = _uiState.value.copy(isbn = action.isbn)
                _uiState.value = newState.copy(isFormValid = validate(newState))
            }

            is AddBookUiAction.OnPagesChange -> {
                val newState = _uiState.value.copy(pages = action.pages)
                _uiState.value = newState.copy(isFormValid = validate(newState))
            }

            AddBookUiAction.OnAddClick -> {
                val state = _uiState.value

                val book = Book(
                    title = state.title,
                    isbn = state.isbn,
                    nbPages = state.pages.toIntOrNull() ?: 0,
                    imageUrl = "https://covers.openlibrary.org/b/isbn/${state.isbn}-L.jpg"
                )

                addBookUseCase(book)
            }
        }
    }
}