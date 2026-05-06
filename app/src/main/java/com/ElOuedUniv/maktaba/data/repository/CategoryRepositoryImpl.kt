package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category

/**
 * In-memory implementation of CategoryRepository
 */
class CategoryRepositoryImpl : CategoryRepository {

    private val categoriesList = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Books about software development and coding",
            iconKey = "code"
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Books about algorithms and data structures",
            iconKey = "functions"
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Books about database design and management",
            iconKey = "database"
        ),
        Category(
            id = "4",
            name = "Mobile Development",
            description = "Books about building mobile applications",
            iconKey = "android"
        ),
        Category(
            id = "5",
            name = "Artificial Intelligence",
            description = "Books about AI and machine learning concepts",
            iconKey = "psychology"
        ),
        Category(
            id = "6",
            name = "Computer Networks",
            description = "Books about networking fundamentals and protocols",
            iconKey = "router"
        )
    )

    override suspend fun getAllCategories(): List<Category> {
        return categoriesList
    }

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }
}
