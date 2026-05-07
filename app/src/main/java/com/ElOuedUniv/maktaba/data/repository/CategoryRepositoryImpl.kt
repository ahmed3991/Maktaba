package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor() : CategoryRepository {

    private val _categoriesList = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Software development and coding",
            iconRes = android.R.drawable.ic_menu_preferences
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Algorithms and data structures",
            iconRes = android.R.drawable.ic_menu_compass
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Database design and management",
            iconRes = android.R.drawable.ic_menu_save
        )
    )

    private val categoriesFlow = MutableSharedFlow<List<Category>>(replay = 1).apply {
        tryEmit(_categoriesList)
    }
    
    override fun getAllCategories(): Flow<List<Category>> = flow {
        delay(1000)
        emitAll(categoriesFlow)
    }

    override suspend fun getCategoryById(id: String): Category? {
        return _categoriesList.find { it.id == id }
    }
}
