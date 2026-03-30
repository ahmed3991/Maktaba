package com.ElOuedUniv.maktaba.presentation.book.category

sealed class CategoryUiAction {
    data class SearchById(val id: Int) : CategoryUiAction()
    object LoadCategories : CategoryUiAction()
}