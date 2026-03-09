package com.ElOuedUniv.maktaba.presentation.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(bookViewModel: BookViewModel) {

    var searchQuery by remember { mutableStateOf("") }

    val books = bookViewModel.getBooks()

    val filteredBooks =
        if (searchQuery.isEmpty()) books
        else books.filter { it.title.contains(searchQuery, ignoreCase = true) }

    val totalBooks = filteredBooks.size
    val totalPages = filteredBooks.sumOf { it.nbPages }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Library") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            // 🔎 Search
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search book by name") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 📊 Statistics
            Text(
                text = "Number of books: $totalBooks",
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Total pages: $totalPages",
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 📚 Book List
            LazyColumn {

                items(filteredBooks) { book ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {

                        Column(modifier = Modifier.padding(12.dp)) {

                            Text(
                                text = book.title,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text("ISBN: ${book.isbn}")
                            Text("Pages: ${book.nbPages}")

                        }

                    }

                }

            }

        }

    }

}