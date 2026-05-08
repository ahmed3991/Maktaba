package com.ElOuedUniv.maktaba.presentation.book.add

import android.net.Uri
<<<<<<< HEAD
=======

>>>>>>> TP4
sealed class AddBookUiAction {
    data class OnTitleChange(val title: String) : AddBookUiAction()
    data class OnIsbnChange(val isbn: String) : AddBookUiAction()
    data class OnPagesChange(val pages: String) : AddBookUiAction()
<<<<<<< HEAD

    data class OnImagePicked(val uri: Uri?) : AddBookUiAction()
=======
    data class OnImageChange(val uri: Uri?) : AddBookUiAction()
>>>>>>> TP4
    object OnAddClick : AddBookUiAction()
}