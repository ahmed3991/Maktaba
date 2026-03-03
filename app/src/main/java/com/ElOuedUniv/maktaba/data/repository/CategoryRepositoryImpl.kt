package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category

class CategoryRepositoryImpl : CategoryRepository {

    private val categoriesList = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Books about software development and coding in various languages"
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Books about algorithms, data structures, and problem-solving"
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Books about database design, SQL, and data management"
        ),
        Category(
            id = "4",
            name = "Mobile Development",
            description = "Books about Android, iOS, and cross-platform development"
        ),
        Category(
            id = "5",
            name = "Artificial Intelligence",
            description = "Books about machine learning, neural networks, and AI concepts"
        )
    )
    
    override fun getAllCategories(): List<Category> {
        return categoriesList
    }

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }
}
