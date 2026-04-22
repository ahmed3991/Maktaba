package com.ElOuedUniv.maktaba.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.presentation.components.BookCoverArt
import com.ElOuedUniv.maktaba.presentation.components.BottomNavBar
import com.ElOuedUniv.maktaba.presentation.components.CircleActionButton
import com.ElOuedUniv.maktaba.presentation.components.DreamyBackground
import com.ElOuedUniv.maktaba.presentation.components.FilterChip
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListScreen(
    uiState: BookUiState,
    onBookClick: (String) -> Unit,
    onAddBookClick: () -> Unit,
    onCategoriesClick: () -> Unit,
    onSearchClick: () -> Unit,
    onSearchQueryChanged: (String) -> Unit,
    onFilterSelected: (String) -> Unit
) {
    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            BottomNavBar(
                selected = "library",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                onCategoriesClick = onCategoriesClick
            )
        }
    ) { paddingValues ->
        DreamyBackground(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                HeaderSection(
                    booksCount = uiState.books.size,
                    onAddBookClick = onAddBookClick,
                    onSearchClick = onSearchClick
                )
                if (uiState.isSearchVisible) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchQueryChanged,
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        placeholder = { Text("Search by title, author, or ISBN") },
                        shape = RoundedCornerShape(22.dp)
                    )
                }
                FilterRow(
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = onFilterSelected
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(uiState.books) { book ->
                        ModernBookCard(
                            book = book,
                            onClick = { onBookClick(book.isbn) },
                            onCategoriesClick = onCategoriesClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderSection(
    booksCount: Int,
    onAddBookClick: () -> Unit,
    onSearchClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Good morning, Sara",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "My Library",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$booksCount books in your collection",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CircleActionButton(
                icon = Icons.Default.Search,
                onClick = onSearchClick
            )
            CircleActionButton(
                icon = Icons.Default.Add,
                accent = true,
                onClick = onAddBookClick
            )
        }
    }
}

@Composable
private fun FilterRow(
    selectedFilter: String,
    onFilterSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        listOf("All", "Reading", "Finished", "Planned").forEach { filter ->
            FilterChip(
                text = filter,
                selected = selectedFilter == filter,
                onClick = { onFilterSelected(filter) }
            )
        }
    }
}

@Composable
private fun ModernBookCard(
    book: Book,
    onClick: () -> Unit,
    onCategoriesClick: () -> Unit
) {
    val progress = readingProgressFor(book)
    val status = readingStatusFor(progress)
    val accent = when (status) {
        "Finished" -> Color(0xFF25C26E)
        "Planned" -> Color(0xFFFF8A42)
        else -> MaterialTheme.colorScheme.primary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box {
                BookCoverArt(
                    imageUrl = book.imageUrl,
                    title = book.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(accent)
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = status,
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(alpha = 0.88f))
                        .clickable(onClick = onCategoriesClick)
                        .padding(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Text(
                text = book.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = authorFor(book),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = book.isbn,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(99.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress)
                            .height(6.dp)
                            .clip(RoundedCornerShape(99.dp))
                            .background(accent)
                    )
                }
                Spacer(modifier = Modifier.padding(horizontal = 8.dp))
                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun readingProgressFor(book: Book): Float {
    return ((book.nbPages % 260) / 260f).coerceIn(0.35f, 1f)
}

private fun readingStatusFor(progress: Float): String {
    return when {
        progress >= 0.98f -> "Finished"
        progress <= 0.42f -> "Planned"
        else -> "Reading"
    }
}

private fun authorFor(book: Book): String {
    return when {
        book.title.contains("Hobbit", ignoreCase = true) -> "J.R.R. Tolkien"
        book.title.contains("Atomic Habits", ignoreCase = true) -> "James Clear"
        book.title.contains("Sapiens", ignoreCase = true) -> "Yuval Noah Harari"
        book.title.contains("Alchemist", ignoreCase = true) -> "Paulo Coelho"
        book.title.contains("Clean Code", ignoreCase = true) -> "Robert C. Martin"
        book.title.contains("Pragmatic", ignoreCase = true) -> "Andrew Hunt"
        else -> "Library Edition"
    }
}
