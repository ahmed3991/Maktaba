package com.ElOuedUniv.maktaba.presentation.book

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ElOuedUniv.maktaba.data.model.Book

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListView(
    viewModel: BookViewModel = hiltViewModel(),
    onCategoriesClick: () -> Unit = {} // ✅ أضفنا الباراميتر
) {
    val uiState by viewModel.uiState.collectAsState()

    // Show dialog when adding book
    if (uiState.isAddingBook) {
        AddBookDialog(
            onDismiss = { viewModel.onAction(BookUiAction.OnDismissAddBook) },
            onConfirm = { title, isbn, pages ->
                viewModel.onAction(
                    BookUiAction.OnAddBookConfirm(
                        title = title,
                        isbn = isbn,
                        nbPages = pages
                    )
                )
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Maktaba") },
                actions = {
                    IconButton(onClick = onCategoriesClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Categories")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.onAction(BookUiAction.OnAddBookClick) }) {
                Icon(Icons.Default.Add, contentDescription = "Add Book")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                if (uiState.books.isEmpty()) {
                    Text(
                        "No books available",
                        modifier = Modifier.align(Alignment.Center)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.books) { book ->
                            BookItem(book)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookItem(book: Book) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(book.title, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("ISBN: ${if (book.isbn.isEmpty()) "Not set" else book.isbn}")
            Text("Pages: ${if (book.nbPages == 0) "Not set" else book.nbPages}")
        }
    }
}