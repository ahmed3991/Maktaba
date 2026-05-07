package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor() : CategoryRepository {

    private val categories = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Books about software development",
            iconUrl = "https://vgwamyoxgrbjctauseqr.supabase.co/storage/v1/object/public/book_covers/programming.png"
        ),
        Category(
            id = "2",
            name = "Databases",
            description = "Books about database systems",
            iconUrl = "https://vgwamyoxgrbjctauseqr.supabase.co/storage/v1/object/public/book_covers/database.png"
        )
    )

    override fun getAllCategories(): Flow<List<Category>> = flow {
        emit(categories)
    }

    override fun getCategoryById(id: String): Category? {
        return categories.find { it.id == id }
    }
}