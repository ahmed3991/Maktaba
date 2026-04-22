package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category


class CategoryRepositoryImpl : CategoryRepository {
    private val categoriesList = listOf(
        Category("1", "Programming", "Software development books"),
        Category("2", "Algorithms", "Data structures and logic"),
        Category("3", "Databases", "SQL and NoSQL design"),
        Category("4", "AI", "Machine learning and intelligence"),
        Category("5", "Networks", "Infrastructure and security")
    )

    override fun getAllCategories(): List<Category> = categoriesList
    override fun getCategoryById(id: String): Category? = categoriesList.find { it.id == id }
}