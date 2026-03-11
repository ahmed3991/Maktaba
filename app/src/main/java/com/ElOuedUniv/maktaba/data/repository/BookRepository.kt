package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepository {

    private val booksList: List<Book> = listOf(
        Book("978-0-13-235088-4", "Clean Code", 464),
        Book("978-0-201-61622-4", "The Pragmatic Programmer", 352),
        Book("978-0-201-63361-0", "Design Patterns", 395),
        Book("978-0-201-48567-7", "Refactoring", 448),
        Book("978-0-596-00712-6", "Head First Design Patterns", 694),

        Book("978-0-262-03384-8", "Introduction to Algorithms", 1312),
        Book("978-1-491-94715-0", "Android Programming: The Big Nerd Ranch Guide", 912),
        Book("978-0-596-52068-7", "Kotlin in Action", 360),
        Book("978-0-13-449416-6", "Effective Java", 416),
        Book("978-1-59327-992-9", "Computer Science Distilled", 176)
    )

}