package com.ElOuedUniv.maktaba.presentation.book

import com.ElOuedUniv.maktaba.data.model.Book

data class BookUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val isAddingBook: Boolean = false
)