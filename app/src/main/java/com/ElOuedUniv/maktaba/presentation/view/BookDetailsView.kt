package com.ElOuedUniv.maktaba.presentation.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.ElOuedUniv.maktaba.presentation.screens.BookDetailsScreen
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@Composable
fun BookDetailsView(
    isbn: String,
    onBackClick: () -> Unit,
    viewModel: BookViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val book = uiState.books.find { it.isbn == isbn }

    BookDetailsScreen(
        book = book,
        isLoading = uiState.isLoading,
        onBackClick = onBackClick
    )
}
