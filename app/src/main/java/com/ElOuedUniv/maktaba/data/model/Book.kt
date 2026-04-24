package com.ElOuedUniv.maktaba.data.model

data class Book(
    val isbn: String,
    val title: String,
    val nbPages: Int = 0,
    val status: String = "Not Started",
    val pagesRead: Int = 0,
    val imageUrl: String? = null,
    val category: String = "General",
    val progress: Int = 0
)
