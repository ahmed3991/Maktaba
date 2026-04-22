package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getBooksUseCase().collect { books ->
                _uiState.update { current ->
                    applyFilters(
                        current.copy(
                            allBooks = books,
                            isLoading = false
                        )
                    )
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { current ->
            applyFilters(current.copy(searchQuery = query))
        }
    }

    fun onFilterSelected(filter: String) {
        _uiState.update { current ->
            applyFilters(current.copy(selectedFilter = filter))
        }
    }

    fun toggleSearch() {
        _uiState.update { current ->
            val isVisible = !current.isSearchVisible
            applyFilters(
                current.copy(
                    isSearchVisible = isVisible,
                    searchQuery = if (isVisible) current.searchQuery else ""
                )
            )
        }
    }

    private fun applyFilters(state: BookUiState): BookUiState {
        val filteredBooks = state.allBooks.filter { book ->
            matchesSearch(book, state.searchQuery) && matchesFilter(book, state.selectedFilter)
        }
        return state.copy(books = filteredBooks)
    }

    private fun matchesSearch(book: Book, query: String): Boolean {
        if (query.isBlank()) return true
        val normalized = query.trim()
        return book.title.contains(normalized, ignoreCase = true) ||
            book.isbn.contains(normalized, ignoreCase = true) ||
            authorFor(book).contains(normalized, ignoreCase = true)
    }

    private fun matchesFilter(book: Book, filter: String): Boolean {
        if (filter == "All") return true
        return statusFor(book).equals(filter, ignoreCase = true)
    }

    private fun statusFor(book: Book): String {
        val progress = ((book.nbPages % 260) / 260f).coerceIn(0.35f, 1f)
        return when {
            progress >= 0.98f -> "Finished"
            progress <= 0.42f -> "Planned"
            else -> "Reading"
        }
    }

    private fun authorFor(book: Book): String {
        return when {
            book.title.contains("Hobbit", ignoreCase = true) -> "J.R.R. Tolkien"
            book.title.contains("Atomic Habits", ignoreCase = true) -> "James Clear"
            book.title.contains("Sapiens", ignoreCase = true) -> "Yuval Noah Harari"
            book.title.contains("Alchemist", ignoreCase = true) -> "Paulo Coelho"
            book.title.contains("Clean Code", ignoreCase = true) -> "Robert C. Martin"
            book.title.contains("Pragmatic", ignoreCase = true) -> "Andrew Hunt"
            else -> "Library Edition"
        }
    }
}
