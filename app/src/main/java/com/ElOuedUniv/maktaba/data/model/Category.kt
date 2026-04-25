package com.ElOuedUniv.maktaba.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class Category(
    val id: String,
    val name: String,
    val description: String,
    val icon: ImageVector? = null,
    val color: String? = null // Hex color string
)
