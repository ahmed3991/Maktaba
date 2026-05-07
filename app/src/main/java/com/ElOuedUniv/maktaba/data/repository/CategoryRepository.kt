package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import kotlinx.coroutines.flow.Flow
import android.net.Uri

interface CategoryRepository {

    fun getAllCategories(): Flow<List<Category>>

    fun getCategoryById(id: String): Category?
    suspend fun updateCategoryImage(categoryId: String, imageUri: Uri): String
}