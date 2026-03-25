package com.ElOuedUniv.maktaba.presentation.view

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ElOuedUniv.maktaba.presentation.screens.BookListScreen
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookUiAction
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookUiEvent
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@Composable
fun BookListView(
    onCategoriesClick: () -> Unit = {},
    viewModel: BookViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is BookUiEvent.ShowToast -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    BookListScreen(
        uiState = uiState,
        totalPages = viewModel.getTotalPages(),
        onAction = viewModel::onAction,
        onCategoriesClick = onCategoriesClick
    )

    if (uiState.isAddingBook) {
        AddBookDialog(
            onDismiss = {
                viewModel.onAction(BookUiAction.OnDismissAddBook)
            },
            onConfirm = { isbn, title, pages ->
                viewModel.onAction(
                    BookUiAction.OnAddBookConfirm(
                        isbn = isbn,
                        title = title,
                        pages = pages
                    )
                )
            }
        )
    }
}
