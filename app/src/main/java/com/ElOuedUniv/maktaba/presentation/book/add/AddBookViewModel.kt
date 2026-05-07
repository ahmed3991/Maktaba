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
                validateInputs() // نعيطوا لها هنا برك
            }
            is AddBookUiAction.OnIsbnChange -> {
                _uiState.update { it.copy(isbn = action.isbn) }
                validateInputs() // ونعيطوا لها هنا
            }
            is AddBookUiAction.OnPagesChange -> {
                _uiState.update { it.copy(nbPages = action.pages) }
                validateInputs() // ونزيدوا نعيطوا لها هنا
            }
            AddBookUiAction.OnAddClick -> {
                addBook()
            }
        }
    }

    private fun addBook() {
        val currentState = _uiState.value
        val book = Book(
            isbn = currentState.isbn,
            title = currentState.title,
            nbPages = currentState.nbPages.toIntOrNull() ?: 0,
            id = 0,
            imageUrl = ""
        )
        addBookUseCase(book)
        _uiState.update { it.copy(isSuccess = true) }
    }

    // هذي الدالة نكتبوها مرة واحدة في الأخير
    private fun validateInputs() {
        val state = _uiState.value
        val isTitleValid = state.title.isNotBlank()
        val isIsbnValid = state.isbn.length == 13
        val isPagesValid = (state.nbPages.toIntOrNull() ?: 0) > 0

        _uiState.update {
            it.copy(isFormValid = isTitleValid && isIsbnValid && isPagesValid)
        }
    }
}