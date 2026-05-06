package com.ElOuedUniv.maktaba.data.local

import android.content.Context
import com.ElOuedUniv.maktaba.data.model.Book
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Singleton
class LocalBookPersistence @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    private val sharedPreferences = context.getSharedPreferences("maktaba_books", Context.MODE_PRIVATE)
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = false
    }

    fun readBooks(): List<Book> {
        val raw = sharedPreferences.getString(KEY_BOOKS, null).orEmpty()
        if (raw.isBlank()) return emptyList()

        return runCatching {
            json.decodeFromString<List<Book>>(raw)
        }.getOrDefault(emptyList())
    }

    fun saveBooks(books: List<Book>) {
        sharedPreferences.edit()
            .putString(KEY_BOOKS, json.encodeToString(books))
            .apply()
    }

    companion object {
        private const val KEY_BOOKS = "saved_books"
    }
}
