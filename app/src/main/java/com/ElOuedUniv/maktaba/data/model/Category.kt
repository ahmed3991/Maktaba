package com.ElOuedUniv.maktaba.data.model

data class Category(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String? = null,
    val iconRes: Int = 0
)