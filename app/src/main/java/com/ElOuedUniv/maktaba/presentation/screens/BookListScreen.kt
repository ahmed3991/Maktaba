package com.ElOuedUniv.maktaba.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel

@Composable
fun BookListScreen(viewModel: BookViewModel) {

    val books by viewModel.books.collectAsState()

    var showFiltered by remember { mutableStateOf(false) }

    val displayedBooks = if (showFiltered)
        books.filter { it.nbPages > 400 }
    else
        books

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFCE4EC))
            .padding(16.dp)
    ) {

        Text(
            text = "Total Books : ${displayedBooks.size}",
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Total Pages : ${displayedBooks.sumOf { it.nbPages }}",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // الأزرار
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Card(
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
                    .clickable { showFiltered = true },
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFC0CB)
                )
            ) {
                Text(
                    text = "Filter > 400 Pages",
                    modifier = Modifier.padding(12.dp),
                    fontWeight = FontWeight.Bold
                )
            }

            Card(
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
                    .clickable { showFiltered = false },
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFC0CB)
                )
            ) {
                Text(
                    text = "All Books",
                    modifier = Modifier.padding(12.dp),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(displayedBooks) { book ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(text = book.title, fontWeight = FontWeight.Bold)

                        Text(text = "ISBN : ${book.isbn}")

                        Text(text = "Number de pages : ${book.nbPages}")
                    }
                }
            }
        }
    }
}



