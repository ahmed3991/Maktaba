package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import com.ElOuedUniv.maktaba.enums.CategoryName

class CategoryRepositoryImpl : CategoryRepository {

    private val categoriesList = listOf(
        Category(
            id ="1",
            name = CategoryName.PROGRAMMING,
            description = "Books about software development, programming languages, and coding practices"
        ),
        Category(
            id = "2",
            name = CategoryName.DESIGN,
            description = "Books about UI/UX design, graphic design, and creativity"
        ),
        Category(
            id = "3",
            name = CategoryName.DATABASE,
            description = "Books about SQL, NoSQL, data modeling, and database management"
        ),
        Category(
            id = "4",
            name = CategoryName.NETWORKING,
            description = "Books about computer networks, protocols, and network security"
        ),
        Category(
            id = "5",
            name = CategoryName.SECURITY,
            description = "Books about cybersecurity, ethical hacking, and information protection"
        )
    )
    
    override fun getAllCategories(): List<Category> {
        return categoriesList
    }

    override fun getCategoryById(id: String): Category? {
        return categoriesList.find{ it.id == id }
    }
}
