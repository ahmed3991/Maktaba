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
            iconRes = android.R.drawable.ic_menu_edit
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Books about algorithms and data structures",
            iconRes = android.R.drawable.ic_menu_sort_by_size
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Books about database design and management",
            iconRes = android.R.drawable.ic_menu_agenda
        ),
        Category(
            id = "4",
            name = "Mobile Development",
            description = "Books about building mobile applications",
            iconRes = android.R.drawable.ic_menu_call
        ),
        Category(
            id = "5",
            name = "Artificial Intelligence",
            description = "Books about AI and machine learning concepts",
            iconRes = android.R.drawable.ic_menu_manage
        ),
        Category(
            id = "6",
            name = "Computer Networks",
            description = "Books about networking fundamentals and protocols",
            iconRes = android.R.drawable.ic_menu_share
        )
    )

    override fun getAllCategories(): List<Category> {
        return categoriesList
    }

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }
}
