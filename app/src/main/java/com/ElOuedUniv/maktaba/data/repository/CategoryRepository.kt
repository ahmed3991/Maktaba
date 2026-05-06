package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category

/**
 * Repository contract for categories
 */
interface CategoryRepository {
    suspend fun getAllCategories(): List<Category>
    fun getCategoryById(id: String): Category?
}
