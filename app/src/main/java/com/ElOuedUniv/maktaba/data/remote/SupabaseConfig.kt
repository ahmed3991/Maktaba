package com.ElOuedUniv.maktaba.data.remote

data class SupabaseConfig(
    val url: String,
    val anonKey: String
) {
    val isConfigured: Boolean
        get() = url.isNotBlank() && anonKey.isNotBlank()

    companion object {
        const val BOOKS_TABLE = "books"
        const val CATEGORIES_TABLE = "categories"
        const val BOOK_COVERS_BUCKET = "book_covers"
    }
}
