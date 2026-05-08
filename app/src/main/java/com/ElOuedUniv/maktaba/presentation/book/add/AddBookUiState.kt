package com.ElOuedUniv.maktaba.presentation.book.add
<<<<<<< HEAD
import android.net.Uri
=======

import android.net.Uri

>>>>>>> TP4
data class AddBookUiState(
    val title: String = "",
    val isbn: String = "",
    val nbPages: String = "",
    val imageUri: Uri? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
<<<<<<< HEAD
    val isFormValid: Boolean = false,
    val titleError: String? = null,
    val isbnError: String? = null,
    val nbPagesError: String? = null,
    val errorMessage: String? = null
)
=======
    val errorMessage: String? = null,
    val titleError: String? = null,
    val isbnError: String? = null,
    val pagesError: String? = null,
    val isFormValid: Boolean = false,
    val imageUri: Uri? = null
)
>>>>>>> TP4
