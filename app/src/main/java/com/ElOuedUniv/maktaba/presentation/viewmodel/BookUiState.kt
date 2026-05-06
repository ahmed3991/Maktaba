package com.ElOuedUniv.maktaba.presentation.viewmodel

import com.ElOuedUniv.maktaba.data.model.Book

data class BookUiState(
    val allBooks: List<Book> = emptyList(),
    val books: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val selectedFilter: String = "All",
    val isSearchVisible: Boolean = false
)
