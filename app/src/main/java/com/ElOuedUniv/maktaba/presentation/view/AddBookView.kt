package com.ElOuedUniv.maktaba.presentation.view

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.ElOuedUniv.maktaba.presentation.screens.AddBookScreen
import com.ElOuedUniv.maktaba.presentation.viewmodel.AddBookUiAction
import com.ElOuedUniv.maktaba.presentation.viewmodel.AddBookUiEvent
import com.ElOuedUniv.maktaba.presentation.viewmodel.AddBookViewModel

@Composable
fun AddBookView(
    onBackClick: () -> Unit,
    viewModel: AddBookViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        viewModel.onAction(AddBookUiAction.OnCoverSelected(uri?.toString()))
    }

    LaunchedEffect(viewModel) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                AddBookUiEvent.NavigateBack -> onBackClick()
                AddBookUiEvent.BookSaved -> {
                    Toast.makeText(context, "Book added successfully", Toast.LENGTH_SHORT).show()
                    onBackClick()
                }
                is AddBookUiEvent.ShowMessage -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    AddBookScreen(
        uiState = uiState,
        onTitleChanged = { viewModel.onAction(AddBookUiAction.OnTitleChanged(it)) },
        onIsbnChanged = { viewModel.onAction(AddBookUiAction.OnIsbnChanged(it)) },
        onPagesChanged = { viewModel.onAction(AddBookUiAction.OnPagesChanged(it)) },
        onCoverClick = { imagePickerLauncher.launch("image/*") },
        onCancelClick = { viewModel.onAction(AddBookUiAction.OnCancelClick) },
        onConfirmClick = { viewModel.onAction(AddBookUiAction.OnConfirmClick) }
    )
}
