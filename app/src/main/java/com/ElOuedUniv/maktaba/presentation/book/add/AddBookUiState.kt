package com.ElOuedUniv.maktaba.presentation.book.add

data class AddBookUiState(
    val title: String = "",
    val titleError: String? = null,
    val isbn: String = "",
    val isbnError: String? = null,
    val nbPages: String = "",
    val nbPagesError: String? = null,
    val isFormValid: Boolean = false,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)
