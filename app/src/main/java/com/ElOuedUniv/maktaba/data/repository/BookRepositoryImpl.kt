package com.ElOuedUniv.maktaba.data.repository

import android.content.Context
import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl(private val context: Context) : BookRepository {

    private val sharedPref = context.getSharedPreferences("books", Context.MODE_PRIVATE)

    override fun getAllBooks(): List<Book> {
        val saved = sharedPref.getString("books", "")

        if (saved.isNullOrEmpty()) return emptyList()

        val books = mutableListOf<Book>()

        val items = saved.split(";;")

        for (item in items) {
            val parts = item.split("|")
            if (parts.size == 3) {
                books.add(
                    Book(
                        isbn = parts[0],
                        title = parts[1],
                        nbPages = parts[2].toInt()
                    )
                )
            }
        }

        return books
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return getAllBooks().find { it.isbn == isbn }
    }

    override fun addBook(book: Book) {
        val current = getAllBooks().toMutableList()
        current.add(book)

        var data = ""

        for (b in current) {
            data += "${b.isbn}|${b.title}|${b.nbPages};;"
        }

        sharedPref.edit().putString("books", data).apply()
    }
}