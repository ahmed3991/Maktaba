package com.ElOuedUniv.maktaba.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Storage
import androidx.compose.ui.graphics.vector.ImageVector

fun resolveCategoryIcon(iconKey: String): ImageVector {
    return when (iconKey.lowercase()) {
        "code" -> Icons.Default.Code
        "functions" -> Icons.Default.Functions
        "database" -> Icons.Default.Storage
        "android" -> Icons.Default.Android
        "psychology" -> Icons.Default.Psychology
        "router" -> Icons.Default.Router
        else -> Icons.Default.AutoStories
    }
}
