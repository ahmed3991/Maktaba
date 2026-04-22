package com.ElOuedUniv.maktaba.presentation.viewmodel

sealed interface AddBookUiAction {
    data class OnTitleChanged(val value: String) : AddBookUiAction
    data class OnIsbnChanged(val value: String) : AddBookUiAction
    data class OnPagesChanged(val value: String) : AddBookUiAction
    data class OnCoverSelected(val uri: String?) : AddBookUiAction
    data object OnConfirmClick : AddBookUiAction
    data object OnCancelClick : AddBookUiAction
}
