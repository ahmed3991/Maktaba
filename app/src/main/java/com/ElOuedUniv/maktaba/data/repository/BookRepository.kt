package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepository {

    private val booksList = listOf(

        Book("978-0-13-235088-4", "Clean Code", 464),
        Book("978-0-596-52068-7", "Head First Java", 720),
        Book("978-0-201-03801-0", "Introduction to Algorithms", 1312),
        Book("978-0-13-449416-6", "Android Programming", 640),
        Book("978-1-59327-599-0", "Automate the Boring Stuff with Python", 504),

        Book("978-0-262-03384-8", "Artificial Intelligence", 1152),
        Book("978-0-134-68175-7", "Design Patterns", 395),
        Book("978-0-07-352332-3", "Database System Concepts", 1376),
        Book("978-1-118-94973-9", "Operating System Concepts", 976),
        Book("978-0-321-35668-0", "Computer Networks", 960)
    )

    fun getAllBooks(): List<Book> {
        return booksList
    }
}
