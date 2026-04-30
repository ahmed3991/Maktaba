package com.ElOuedUniv.maktaba.data.model

/**
 * Book data model
 * Represents a book in the library
 *
 * @property id Unique identifier for the book
 * @property isbn International Standard Book Number (unique identifier)
 * @property title Book title
 * @property nbPages Number of pages in the book
 * @property imageUrl URL for book cover image
 * @property readingStatus Current reading status
 * @property progress Reading progress (0.0 to 1.0)
 */
data class Book(
    val id: String = "",
    val isbn: String,
    val title: String,
    val nbPages: Int,
    val imageUrl: String? = null,
    val readingStatus: ReadingStatus = ReadingStatus.NOT_STARTED,
    val progress: Float = 0f
)

enum class ReadingStatus {
    NOT_STARTED, READING, FINISHED
}