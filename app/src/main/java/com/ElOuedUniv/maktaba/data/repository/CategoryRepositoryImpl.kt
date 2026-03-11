package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category

class CategoryRepositoryImpl : CategoryRepository {

    private val categoriesList = listOf(
        Category("1", "Programming", "Books about coding"),
        Category("2", "Algorithms", "Books about algorithms"),
        Category("3", "Databases", "Books about databases"),
        Category("4", "Web Development", "Books about websites"),
        Category("5", "Artificial Intelligence", "Books about AI")
    )

    override fun getAllCategories(): List<Category> {
        return categoriesList
    }

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }

}