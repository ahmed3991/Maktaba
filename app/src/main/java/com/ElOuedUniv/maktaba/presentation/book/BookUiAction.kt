package com.ElOuedUniv.maktaba.presentation.book

/**
 * UI Actions representing user interactions on the Book screen.
 */
sealed interface BookUiAction {
    object RefreshBooks : BookUiAction
    object OnAddBookClick : BookUiAction
    object OnDismissAddBook : BookUiAction
    data class OnChangeGridColumns(val count: Int) : BookUiAction // New action to toggle grid view
    data class OnAddBookConfirm(val title: String, val isbn: String, val nbPages: Int) : BookUiAction
}
