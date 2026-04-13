package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBookByIsbnUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class BookViewModel(
    private val getBooksUseCase: GetBooksUseCase, private val getBookByIsbnUseCase: GetBookByIsbnUseCase
) : ViewModel() {

    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _booksSearch = MutableStateFlow<List<Book>>(emptyList())
    val booksSearch: StateFlow<List<Book>> = _booksSearch.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val filteredBooks: StateFlow<List<Book>> = combine(_books, _searchQuery) { books, query ->
        if (query.isBlank()) books
        else books.filter { it.title.contains(query, ignoreCase = true) || it.isbn == query }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())


    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val bookList = getBooksUseCase()
                _books.value = bookList
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    //ISBN search function
    fun searchBookByIsbn(isbn: String): Book? {
        return getBookByIsbnUseCase(isbn)
    }

    fun refreshBooks() {
        loadBooks()
    }
}

