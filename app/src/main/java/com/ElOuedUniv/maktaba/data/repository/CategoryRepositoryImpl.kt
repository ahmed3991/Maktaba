package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.R
import com.ElOuedUniv.maktaba.data.model.Category

/**
 * Implementation of CategoryRepository
 * Provides in-memory category data for the library
 *
 * This class implements the CategoryRepository interface,
 * following the Repository Pattern to abstract the data source.
 */
class CategoryRepositoryImpl : CategoryRepository {

    /**
     * In-memory list of categories
     * In a real app, this data would come from a database or API
     */
    private val categoriesList = mutableListOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Books about software development and coding",
            iconRes = R.drawable.ic_cat_programming
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Books about algorithms and data structures",
            iconRes = R.drawable.ic_cat_algorithms
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Books about database design and management",
            iconRes = R.drawable.ic_cat_databases
        ),
        Category(
            id = "4",
            name = "Computer Networks",
            description = "Books about networking protocols and architecture",
            iconRes = R.drawable.ic_cat_networks
        ),
        Category(
            id = "5",
            name = "Operating Systems",
            description = "Books about OS concepts and system programming",
            iconRes = R.drawable.ic_cat_os
        )
    )

    /**
     * Get all categories from the repository
     * @return List of all categories
     */
    override fun getAllCategories(): List<Category> {
        return categoriesList
    }

    /**
     * Get a category by its ID
     * Uses .find { } to search the list for a matching element
     *
     * @param id The unique identifier of the category to find
     * @return The first matching category, or null if not found
     */
    override fun getCategoryById(id: String): Category? {
        return categoriesList.find { it.id == id }
    }

    override suspend fun addCategory(category: Category) {
        categoriesList.add(category)
    }
}
