package com.ElOuedUniv.maktaba.presentation.viewmodel

sealed interface BookUiEvent {
    data class ShowToast(val message: String) : BookUiEvent
}
