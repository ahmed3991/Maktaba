package com.ElOuedUniv.maktaba.presentation.book

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.ElOuedUniv.maktaba.data.model.Book
import kotlin.math.abs

fun Book.readingStatus(): String {
    return if (abs(isbn.hashCode()) % 3 == 0) "Finished" else "Reading"
}

fun Book.readingProgress(): Float {
    return if (readingStatus() == "Finished") 1f else 0.6f
}

fun Book.coverBrush(): Brush {
    val palettes = listOf(
        listOf(Color(0xFF1D4ED8), Color(0xFF60A5FA)),
        listOf(Color(0xFF7C3AED), Color(0xFFC4B5FD)),
        listOf(Color(0xFF0F766E), Color(0xFF5EEAD4)),
        listOf(Color(0xFFB45309), Color(0xFFFCD34D))
    )
    val colors = palettes[abs((isbn + title).hashCode()) % palettes.size]
    return Brush.linearGradient(colors)
}
