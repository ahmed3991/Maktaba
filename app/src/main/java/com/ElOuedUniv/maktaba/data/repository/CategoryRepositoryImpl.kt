package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category

class CategoryRepositoryImpl : CategoryRepository {

    private val categoriesList = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Books about software development and coding"
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Books about algorithms and data structures"
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Books about database design and management"
        ),
        // Adding 2 more
        Category(
            id = "4",
            name = "CyberSecurity",
            description = "Protecting computers, networks, and data from unauthorized access, attacks, and damage, ensuring digital safety and privacy"
        ),
        Category(
            id = "5",
            name = "Data Analyseis",
            description = "The process of examining, interpreting, and transforming data to extract insights, identify patterns, and support decision-making."
        ),
    )

    override fun getAllCategories(): List<Category> {
        return categoriesList
    }

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }
}
