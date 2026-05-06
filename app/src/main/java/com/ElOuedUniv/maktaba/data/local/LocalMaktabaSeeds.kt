package com.ElOuedUniv.maktaba.data.local

import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.data.model.Category

object LocalMaktabaSeeds {

    fun books(): List<Book> = listOf(
        Book(
            isbn = "9780132350884",
            title = "Clean Code",
            nbPages = 464,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780132350884-L.jpg"
        ),
        Book(
            isbn = "9780135957059",
            title = "The Pragmatic Programmer",
            nbPages = 352,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780135957059-L.jpg"
        ),
        Book(
            isbn = "9780201633610",
            title = "Design Patterns",
            nbPages = 416,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780201633610-L.jpg"
        ),
        Book(
            isbn = "9780134757599",
            title = "Refactoring",
            nbPages = 448,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780134757599-L.jpg"
        ),
        Book(
            isbn = "9781492078005",
            title = "Head First Design Patterns",
            nbPages = 669,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781492078005-L.jpg"
        ),
        Book(
            isbn = "9780262046305",
            title = "Introduction to Algorithms",
            nbPages = 1312,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780262046305-L.jpg"
        ),
        Book(
            isbn = "9780134685991",
            title = "Effective Java",
            nbPages = 416,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780134685991-L.jpg"
        ),
        Book(
            isbn = "9781617293290",
            title = "Kotlin in Action",
            nbPages = 360,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781617293290-L.jpg"
        ),
        Book(
            isbn = "9780134706054",
            title = "Android Programming: The Big Nerd Ranch Guide",
            nbPages = 695,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780134706054-L.jpg"
        ),
        Book(
            isbn = "9780078022159",
            title = "Database System Concepts",
            nbPages = 1376,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780078022159-L.jpg"
        ),
        Book(
            isbn = "9781492056355",
            title = "Learning SQL",
            nbPages = 394,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781492056355-L.jpg"
        ),
        Book(
            isbn = "9781098104030",
            title = "Designing Data-Intensive Applications",
            nbPages = 616,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781098104030-L.jpg"
        ),
        Book(
            isbn = "9781491978238",
            title = "Kotlin: Up and Running",
            nbPages = 344,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781491978238-L.jpg"
        ),
        Book(
            isbn = "9781098133917",
            title = "Learning Modern Linux",
            nbPages = 438,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781098133917-L.jpg"
        ),
        Book(
            isbn = "9780321751041",
            title = "Computer Networking: A Top-Down Approach",
            nbPages = 864,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780321751041-L.jpg"
        ),
        Book(
            isbn = "9781098143398",
            title = "System Design Interview",
            nbPages = 322,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781098143398-L.jpg"
        ),
        Book(
            isbn = "9781449331818",
            title = "Learning JavaScript Design Patterns",
            nbPages = 254,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781449331818-L.jpg"
        ),
        Book(
            isbn = "9780596009205",
            title = "Head First Java",
            nbPages = 688,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9780596009205-L.jpg"
        ),
        Book(
            isbn = "9781491904244",
            title = "Kotlin for Android Developers",
            nbPages = 384,
            imageUrl = "https://covers.openlibrary.org/b/isbn/9781491904244-L.jpg"
        )
    )

    fun categories(): List<Category> = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Clean architecture, Kotlin, and code craftsmanship.",
            iconKey = "code"
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Problem solving, data structures, and competitive thinking.",
            iconKey = "functions"
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "SQL, persistence, and cloud-ready data modeling.",
            iconKey = "database"
        ),
        Category(
            id = "4",
            name = "Mobile Development",
            description = "Android, Compose, UX, and modern app delivery.",
            iconKey = "android"
        ),
        Category(
            id = "5",
            name = "Artificial Intelligence",
            description = "Machine learning, reasoning, and practical AI systems.",
            iconKey = "psychology"
        ),
        Category(
            id = "6",
            name = "Networks",
            description = "Connectivity, protocols, security, and distributed systems.",
            iconKey = "router"
        )
    )
}
