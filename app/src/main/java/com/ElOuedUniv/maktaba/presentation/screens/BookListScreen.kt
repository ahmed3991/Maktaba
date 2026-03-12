package com.ElOuedUniv.maktaba.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@Composable
fun BookListScreen(
    viewModel: BookViewModel,
    modifier: Modifier = Modifier
) {
    val books by viewModel.books.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // ===========================
        // عداد الكتب + مجموع الصفحات
        // ===========================
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF4CAF50)) // أخضر
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total Books: ${books.size}",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Total Pages: ${books.sumOf { it.nbPages }}",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ===========================
        // قائمة الكتب
        // ===========================
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(books) { book ->
                BookCard(book)
            }
        }
    }
}

// ===========================
// بطاقة لكل كتاب
// ===========================
@Composable
fun BookCard(book: Book) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(text = book.title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "ISBN: ${book.isbn}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Pages: ${book.nbPages}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}