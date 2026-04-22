package com.ElOuedUniv.maktaba.data.model

import kotlinx.serialization.Serializable

/**
 * Data model for book categories
 */
@Serializable
data class Category(
    val id: String,
    val name: String,
    val description: String,
    val iconKey: String = "menu_book"
)
