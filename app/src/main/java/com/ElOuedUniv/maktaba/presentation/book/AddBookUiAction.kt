package com.ElOuedUniv.maktaba.presentation.book

sealed interface AddBookUiAction {
    data class OnTitleChange(val title: String) : AddBookUiAction
    data class OnIsbnChange(val isbn: String) : AddBookUiAction
    data class OnPagesChange(val pages: String) : AddBookUiAction
    data class OnCategoryChange(val categoryId: String) : AddBookUiAction
    data class OnCoverImageSelected(val imageUrl: String?) : AddBookUiAction
    object OnConfirmClick : AddBookUiAction
}
