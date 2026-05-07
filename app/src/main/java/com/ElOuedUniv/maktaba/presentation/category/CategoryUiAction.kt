package com.ElOuedUniv.maktaba.presentation.category

import android.net.Uri

sealed interface CategoryUiAction {
    object RefreshCategories : CategoryUiAction
    object OnBackClick : CategoryUiAction
    data class OnUpdateCategoryImage(val categoryId: String, val imageUri: Uri) : CategoryUiAction
}