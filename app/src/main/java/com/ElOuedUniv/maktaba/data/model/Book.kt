package com.ElOuedUniv.maktaba.data.model

enum class BookStatus {
    READING, COMPLETED, WANT_TO_READ
}

data class Book(
    val isbn: String,
    val title: String,
    val nbPages: Int,
    val currentPage: Int = 0,
    val status: BookStatus = BookStatus.WANT_TO_READ,
    val imageUrl: String? = null
)
