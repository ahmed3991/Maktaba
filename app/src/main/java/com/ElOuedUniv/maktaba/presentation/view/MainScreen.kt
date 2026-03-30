package com.ElOuedUniv.maktaba.presentation.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ElOuedUniv.maktaba.data.repository.CategoryRepositoryImpl
import com.ElOuedUniv.maktaba.presentation.book.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(bookViewModel: BookViewModel) {

    var showCategories by remember { mutableStateOf(false) }
    var categorySearchId by remember { mutableStateOf("") }

    val uiState by bookViewModel.uiState.collectAsState()

    val books = uiState.books
    val searchQuery = uiState.searchQuery

    val filteredBooks =
        if (searchQuery.isEmpty()) books
        else books.filter { it.title.contains(searchQuery, ignoreCase = true) }

    val totalBooks = filteredBooks.size
    val totalPages = filteredBooks.sumOf { it.nbPages }

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text(if (showCategories) "Categories" else "Library") },

                navigationIcon = {
                    if (showCategories) {
                        IconButton(onClick = { showCategories = false }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    }
                },

                actions = {
                    if (!showCategories) {
                        IconButton(onClick = { showCategories = true }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                }
            )
        },

        floatingActionButton = {

            if (!showCategories) {

                FloatingActionButton(
                    onClick = {
                        bookViewModel.onAction(BookUiAction.OnAddBookClick)
                    }
                ) {
                    Text("+")
                }

            }

        }

    ) { padding ->

        if (showCategories) {

            val categoryRepository = CategoryRepositoryImpl()

            val categories =
                categoryRepository.getAllCategories().sortedBy { it.name }

            val filteredCategories =
                if (categorySearchId.isEmpty()) categories
                else categories.filter {
                    it.id.toString().contains(categorySearchId)
                }

            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {

                Text("Number of categories: ${categories.size}")

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = categorySearchId,
                    onValueChange = { categorySearchId = it },
                    label = { Text("Search category by ID") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {

                    items(filteredCategories) { category ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {

                            Column(modifier = Modifier.padding(12.dp)) {

                                Text("ID: ${category.id}")
                                Text("Name: ${category.name}")
                                Text("Description: ${category.description}")

                            }

                        }

                    }

                }

            }

        } else {

            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        bookViewModel.onAction(
                            BookUiAction.OnSearchChange(it)
                        )
                    },
                    label = { Text("Search book by name") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Number of books: $totalBooks")
                Text("Total pages: $totalPages")

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {

                    items(filteredBooks) { book ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {

                            Column(modifier = Modifier.padding(12.dp)) {

                                Text("Title: ${book.title}")
                                Text("ISBN: ${book.isbn}")
                                Text("Pages: ${book.nbPages}")

                            }

                        }

                    }

                }

            }

        }

        if (uiState.isAddingBook) {

            AddBookDialog(

                onDismiss = {
                    bookViewModel.onAction(BookUiAction.OnDismissAddBook)
                },

                onConfirm = { book ->
                    bookViewModel.onAction(
                        BookUiAction.OnAddBookConfirm(book)
                    )
                }

            )

        }

    }

}