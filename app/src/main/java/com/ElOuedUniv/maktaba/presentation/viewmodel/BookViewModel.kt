package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Book
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import kotlinx.coroutines.flow.* // استيراد شامل للـ flows بما فيها combine
import kotlinx.coroutines.launch

/**
 * ViewModel المحدث ليشمل Bonus 1, 2, 3
 */
class BookViewModel(
    private val getBooksUseCase: GetBooksUseCase
) : ViewModel() {

    // القائمة الأصلية للكتب القادمة من Repository
    private val _books = MutableStateFlow<List<Book>>(emptyList())

    // --- حل Bonus 3: منطق التصفية ---
    // متغير لمراقبة هل المستخدم فعل زر "الكتب الطويلة" أم لا
    private val _isFilterActive = MutableStateFlow(false)
    val isFilterActive: StateFlow<Boolean> = _isFilterActive.asStateFlow()

    // القائمة التي تظهر في الواجهة (تتأثر بالتصفية تلقائياً)
    val books: StateFlow<List<Book>> = combine(_books, _isFilterActive) { allBooks, filterActive ->
        if (filterActive) {
            // تنفيذ منطق Bonus 3
            allBooks.filter { it.nbPages > 400 }
        } else {
            allBooks
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // --- حل Bonus 2: إجمالي الصفحات (للقائمة المعروضة حالياً) ---
    val totalPages: StateFlow<Int> = books
        .map { bookList -> bookList.sumOf { it.nbPages } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadBooks()
    }

    // دالة لتغيير حالة التصفية عند الضغط على الزر في الواجهة
    fun toggleFilter() {
        _isFilterActive.value = !_isFilterActive.value
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val bookList = getBooksUseCase()
                _books.value = bookList
            } catch (e: Exception) {
                // معالجة الخطأ إذا حدث
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshBooks() {
        loadBooks()
    }
}