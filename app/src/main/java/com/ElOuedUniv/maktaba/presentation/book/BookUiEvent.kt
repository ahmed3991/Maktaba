package com.ElOuedUniv.maktaba.presentation.book

/**
 * UI Events representing one-time actions sent from the ViewModel to the UI.
 */
sealed interface BookUiEvent {
    data class ShowToast(val message: String) : BookUiEvent
    object NavigateToCategories : BookUiEvent
}
