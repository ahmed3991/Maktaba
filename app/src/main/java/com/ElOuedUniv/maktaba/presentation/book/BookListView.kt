package com.ElOuedUniv.maktaba.presentation.book

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.presentation.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListView(
    onCategoriesClick: () -> Unit = {},
    onAddBookClick: () -> Unit = {},
    onBookClick: (String) -> Unit = {},
    viewModel: BookViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "MY LIBRARY",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp,
                            color = DarkBrown
                        )
                    )
                },
                actions = {
                    // Button to change grid columns (1, 2, or 3)
                    IconButton(onClick = {
                        val nextCount = when (uiState.gridColumnCount) {
                            1 -> 2
                            2 -> 3
                            else -> 1
                        }
                        viewModel.onAction(BookUiAction.OnChangeGridColumns(nextCount))
                    }) {
                        Icon(
                            imageVector = when(uiState.gridColumnCount) {
                                1 -> Icons.AutoMirrored.Filled.List
                                2 -> Icons.Default.GridView
                                else -> Icons.Default.ViewColumn
                            },
                            contentDescription = "Change View",
                            tint = VibrantBlue
                        )
                    }

                    // Three dots menu for Categories
                    Box {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Menu", tint = DarkBrown)
                        }
                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Explore Categories", fontWeight = FontWeight.Bold) },
                                onClick = {
                                    showMenu = false
                                    onCategoriesClick()
                                }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = SoftBlue,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddBookClick,
                containerColor = VibrantOrange,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.size(64.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Book", modifier = Modifier.size(32.dp))
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = VibrantOrange
                )
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(uiState.gridColumnCount), // Dynamic column count
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    itemsIndexed(uiState.books) { index, book ->
                        val cardColor = when (index % 4) {
                            0 -> SoftPink
                            1 -> SoftGreen
                            2 -> SoftOrange
                            else -> SoftYellow
                        }
                        BookGridItem(
                            book = book,
                            accentColor = cardColor,
                            isCompact = uiState.gridColumnCount == 3, // Smaller icons if 3 columns
                            onClick = { onBookClick(book.isbn) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BookGridItem(book: Book, accentColor: Color, isCompact: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        // Book Cover
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.8f),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = accentColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black.copy(alpha = 0.1f))
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                if (book.imageUrl != null) {
                    AsyncImage(
                        model = book.imageUrl,
                        contentDescription = book.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(
                        text = book.title,
                        modifier = Modifier.padding(if (isCompact) 4.dp else 12.dp),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (isCompact) 10.sp else 14.sp,
                        color = DarkBrown.copy(alpha = 0.6f)
                    )
                }
            }
        }

        if (!isCompact) {
            Spacer(modifier = Modifier.height(8.dp))

            // Book Info Card (only show if not too cramped)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = book.title,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp,
                        maxLines = 1,
                        color = Color.Black
                    )
                    
                    Spacer(modifier = Modifier.height(6.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("ISBN:", fontSize = 7.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                            Text(book.isbn.takeLast(5), fontSize = 9.sp, fontWeight = FontWeight.Bold, color = DarkBrown)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Status:", fontSize = 7.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                            Text("Reading", fontSize = 8.sp, fontWeight = FontWeight.Black, color = VibrantGreen)
                        }
                    }
                }
            }
        } else {
            // Very minimal text for 3-column view
            Text(
                text = book.title,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                maxLines = 1,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
            )
        }
    }
}
