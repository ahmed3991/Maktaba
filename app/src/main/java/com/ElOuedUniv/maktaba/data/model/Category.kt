package com.ElOuedUniv.maktaba.data.model

data class Category(
    val id: String,
    val name: String,
    val description: String,
    val iconRes: Int = 0   // ← Task 2.2
)