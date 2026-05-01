package com.ElOuedUniv.maktaba.presentation.book

data class AddBookUiState(
    val title: String = "",
    val isbn: String = "",
    val pages: String = "",
    val imageUrl: String? = null,
    val titleError: String? = null,
    val isbnError: String? = null,
    val pagesError: String? = null,
    val categoryId: String? = null,
    val isFormValid: Boolean = false,
    val isSuccess: Boolean = false
)
