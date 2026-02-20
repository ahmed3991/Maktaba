package com.ElOuedUniv.maktaba.presentation.viewmodel



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine


/**
 * ViewModel for managing book-related UI state
 * This follows the MVVM pattern where ViewModel acts as a bridge between
 * the UI and the business logic (Use Cases)
 */
class BookViewModel(
    private val getBooksUseCase: GetBooksUseCase
) : ViewModel() {

    // Private mutable state for internal use
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    // ---------------- البحث ----------------
    private val _query = MutableStateFlow("")  // نص البحث الحالي
    val query: StateFlow<String> = _query.asStateFlow()
    //
    val filteredBooks: StateFlow<List<Book>> = combine(_books, _query) { books, q ->
        if (q.isBlank()) books
        else books.filter { it.title.contains(q, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setSearchQuery(newQuery: String) {
        _query.value = newQuery
    }
    // Public immutable state for UI observation
    val books: StateFlow<List<Book>> = _books.asStateFlow()
    //

    // Loading state
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    //
    val totalBooks: StateFlow<Int> =
        books.map { it.size }
            .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    init {
        // Load books when ViewModel is created
        loadBooks()
    }
    //

    val totalPages: StateFlow<Int> = books
        .map { list -> list.sumOf { it.nbPages } }
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    //


    /**
     * Load all books from the use case
     */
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

    /**
     * Refresh the books list
     * Can be called from UI to reload data
     */
    fun refreshBooks() {
        loadBooks()
    }

    fun loadLongBooks() {
        viewModelScope.launch {
            _books.value = getBooksUseCase.getLongBooks()
        }
    }

}