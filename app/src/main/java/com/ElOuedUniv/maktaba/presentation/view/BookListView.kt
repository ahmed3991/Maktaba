package com.ElOuedUniv.maktaba.presentation.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.ElOuedUniv.maktaba.presentation.screens.BookListScreen
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@Composable
fun BookListView(
    onBookClick: (String) -> Unit,
    onAddBookClick: () -> Unit,
    onCategoriesClick: () -> Unit,
    viewModel: BookViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    BookListScreen(
        uiState = uiState,
        onBookClick = onBookClick,
        onAddBookClick = onAddBookClick,
        onCategoriesClick = onCategoriesClick,
        onSearchClick = viewModel::toggleSearch,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        onFilterSelected = viewModel::onFilterSelected
    )
}
