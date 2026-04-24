package com.ElOuedUniv.maktaba.data.model

data class Book(

    val title: String,
    val isbn: String,
    val nbPages: Int,
    val imageUrl: String? = null,
    val status: String = "Not Started",
    val description: String = "",
    val pagesRead: Int = 0
)

