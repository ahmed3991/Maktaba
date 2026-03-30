package com.ElOuedUniv.maktaba.presentation.book

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ElOuedUniv.maktaba.data.model.Book

@Composable
fun AddBookDialog(
    onDismiss: () -> Unit,
    onConfirm: (Book) -> Unit
) {

    var title by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }
    var pages by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = { Text("Add Book") },

        text = {

            Column {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = isbn,
                    onValueChange = { isbn = it },
                    label = { Text("ISBN") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = pages,
                    onValueChange = { pages = it },
                    label = { Text("Pages") }
                )
            }
        },

        confirmButton = {

            Button(
                onClick = {
                    val book = Book(
                        isbn = isbn,
                        title = title,
                        nbPages = pages.toIntOrNull() ?: 0
                    )
                    onConfirm(book)
                }
            ) {
                Text("Add")
            }
        },

        dismissButton = {

            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}