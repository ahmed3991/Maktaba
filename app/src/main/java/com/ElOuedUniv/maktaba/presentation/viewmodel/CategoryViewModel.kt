package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Category
import com.ElOuedUniv.maktaba.domain.usecase.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var allCategories: List<Category> = emptyList()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                allCategories = getCategoriesUseCase()
                _categories.value = filterCategories(allCategories, _searchQuery.value)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshCategories() {
        loadCategories()
    }

    fun getCategoryById(id: String): Category? {
        return categories.value.find { it.id == id }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        _categories.value = filterCategories(allCategories, query)
    }

    fun clearSearch() {
        onSearchQueryChanged("")
    }

    private fun filterCategories(categories: List<Category>, query: String): List<Category> {
        if (query.isBlank()) return categories
        return categories.filter { category ->
            category.name.contains(query, ignoreCase = true) ||
                category.description.contains(query, ignoreCase = true)
        }
    }
}
