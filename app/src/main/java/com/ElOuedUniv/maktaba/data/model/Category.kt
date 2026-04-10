package com.ElOuedUniv.maktaba.data.model

import com.ElOuedUniv.maktaba.enums.CategoryName
data class Category(
    val id: String,
    val name: CategoryName,
    val description: String? = null,
)
