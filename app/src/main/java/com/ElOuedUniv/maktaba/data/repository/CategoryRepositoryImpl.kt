package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category

class CategoryRepositoryImpl : CategoryRepository {
        private val categoriesList = listOf(

            Category(
                id = "1",
                name = "Programming",
                description = "Books about programming"
            ),

            Category(
                id = "2",
                name = "Algorithms",
                description = "Books about algorithms"
            ),

            Category(
                id = "3",
                name = "Databases",
                description = "Books about databases"
            ),

            Category(
                id = "4",
                name = "Web Development",
                description = "Books about web development"
            ),

            Category(
                id = "5",
                name = "Artificial Intelligence",
                description = "Books about AI"
            )
        )

        override fun getAllCategories(): List<Category> {
            return categoriesList
        }

        override fun getCategoryById(id: String): Category? {
            return categoriesList.find { it.id == id }
        }
    }