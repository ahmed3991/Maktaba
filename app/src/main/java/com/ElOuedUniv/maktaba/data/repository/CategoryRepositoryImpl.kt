package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor() : CategoryRepository {

    private val categoriesList = listOf(
        Category(
            id = "1",
            name = "Software Engineering",
            description = "Books about software engineering principles and practices",
            iconRes = 0
        ),
        Category(
            id = "2",
            name = "Software Architecture",
            description = "Books about system design and architecture patterns",
            iconRes = 0
        ),
        Category(
            id = "3",
            name = "Web Development",
            description = "Books about building websites and web applications",
            iconRes = 0
        ),
        Category(
            id = "4",
            name = "Java Programming",
            description = "Books about Java language and object-oriented programming",
            iconRes = 0
        ),
        Category(
            id = "5",
            name = "Backend Development",
            description = "Books about server-side development and APIs",
            iconRes = 0
        )
    )

    override fun getAllCategories(): List<Category> = categoriesList

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }
}