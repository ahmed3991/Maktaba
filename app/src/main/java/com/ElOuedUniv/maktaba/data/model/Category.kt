package com.ElOuedUniv.maktaba.data.model

import kotlinx.serialization.Serializable

/**
 * Category data model
 * Represents a book category in the library
 *
 * @property id Unique identifier for the category (e.g., "1", "2", "3")
 * @property name Category name (e.g., "Fiction", "Science", "History")
 * @property description Brief description of the category
 */
@Serializable
data class Category(
    val id: String,
    val name: String,
    val description: String,
    val iconRes: Int = 0
)
