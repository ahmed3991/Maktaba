package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class BookViewModel(private val getBooksUseCase: GetBooksUseCase) : ViewModel() {

    private val _allBooks = MutableStateFlow<List<Book>>(emptyList())

    // حالة البحث (النص المكتوب)
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // القائمة المفلترة حسب البحث
    val books: StateFlow<List<Book>> = combine(_allBooks, _searchQuery) { books, query ->
        if (query.isEmpty()) books
        else books.filter { it.title.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    val totalPages: StateFlow<Int> = books
        .map { list -> list.sumOf { it.nbPages } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    init { loadBooks() }

    private fun loadBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            _allBooks.value = getBooksUseCase()
            _isLoading.value = false
        }
    }

    // دالة لتحديث نص البحث من الواجهة
    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }
}