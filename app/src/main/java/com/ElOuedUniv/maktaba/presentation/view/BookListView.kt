package com.ElOuedUniv.maktaba.presentation.view

import androidx.compose.runtime.Composable
import com.ElOuedUniv.maktaba.presentation.screens.BookListScreen
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@Composable
fun BookListView(
    viewModel: BookViewModel,
    onCategoriesClick: () -> Unit
) {
    BookListScreen(
        viewModel = viewModel,
        onCategoriesClick = onCategoriesClick
    )
}
