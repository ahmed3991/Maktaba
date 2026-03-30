package com.ElOuedUniv.maktaba.presentation.book.category

sealed class CategoryUiEvent {
    object NavigateBack : CategoryUiEvent()
    data class ShowMessage(val message: String) : CategoryUiEvent()
}