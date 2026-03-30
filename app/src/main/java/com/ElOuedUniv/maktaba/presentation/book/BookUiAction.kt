package com.ElOuedUniv.maktaba.presentation.book

import com.ElOuedUniv.maktaba.data.model.Book

sealed interface BookUiAction {

    data class OnSearchChange(val query: String) : BookUiAction

    data object OnAddBookClick : BookUiAction

    data object OnDismissAddBook : BookUiAction

    data class OnAddBookConfirm(val book: Book) : BookUiAction
}