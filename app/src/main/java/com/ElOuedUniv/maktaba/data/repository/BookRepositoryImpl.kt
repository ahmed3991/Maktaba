package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Book

class BookRepositoryImpl : BookRepository {

    private val booksList = listOf(
        Book(isbn = "978-0-13-539854-8", title = "Clean Code", nbPages = 673),
        Book(isbn = "978-0-13-595705-9", title = "The Pragmatic Programmer", nbPages = 321),
        Book(isbn = "978-0-20-171594-1", title = "Design Patterns Explained", nbPages = 334),
        Book(isbn = "978-0-13-306526-8", title = "Refactoring", nbPages = 464),
        Book(isbn = "978-1-49-207797-8", title = "Head First Design Patterns", nbPages = 672),
        Book(isbn = "978-0-46-507299-6", title = "The Design of Everyday Things", nbPages = 384),
        Book(isbn = "978-0-59-385278-1", title = "The Making of a Manager", nbPages = 336),
        Book(isbn = "978-1-11-961258-2", title = "Flutter For Dummies", nbPages = 384),
        Book(isbn = "978-0-26-229687-8", title = "Living with Complexity", nbPages = 308),
        Book(isbn = "978-1-29-206195-5", title = "Modern Operating Systems", nbPages = 1136)
    )
    
    override fun getAllBooks(): List<Book> {
        return booksList
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }
}

