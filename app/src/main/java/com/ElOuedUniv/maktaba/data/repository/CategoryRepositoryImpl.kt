package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor() : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> = flow {
        emit(
            listOf(
                Category(
                    id = "1",
                    name = "Programming",
                    description = "Books about coding"
                ),
                Category(
                    id = "2",
                    name = "Design",
                    description = "Books about design patterns"
                ),
                Category(
                    id = "3",
                    name = "Databases",
                    description = "Books about databases"
                )
            )
        )
    }
}