package com.ElOuedUniv.maktaba.presentation.viewmodel

sealed interface BookUiAction {
    data object OnAddBookClick : BookUiAction
    data object OnDismissAddBook : BookUiAction
    data class OnAddBookConfirm(
        val isbn: String,
        val title: String,
        val pages: String
    ) : BookUiAction
}
