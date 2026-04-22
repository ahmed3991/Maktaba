package com.ElOuedUniv.maktaba.presentation.viewmodel

sealed interface AddBookUiEvent {
    data object NavigateBack : AddBookUiEvent
    data object BookSaved : AddBookUiEvent
    data class ShowMessage(val message: String) : AddBookUiEvent
}
