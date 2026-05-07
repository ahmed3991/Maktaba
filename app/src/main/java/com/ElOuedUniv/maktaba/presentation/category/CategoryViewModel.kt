package com.ElOuedUniv.maktaba.presentation.category

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Category
import com.ElOuedUniv.maktaba.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _isLoading.value = true
            categoryRepository.getAllCategories()
                .catch { _isLoading.value = false }
                .collect { categoryList ->
                    _categories.value = categoryList
                    _isLoading.value = false
                }
        }
    }

    fun onAction(action: CategoryUiAction) {
        when (action) {
            CategoryUiAction.RefreshCategories -> loadCategories()
            CategoryUiAction.OnBackClick -> {}
            is CategoryUiAction.OnUpdateCategoryImage -> {
                uploadCategoryImage(action.categoryId, action.imageUri)
            }
        }
    }

    private fun uploadCategoryImage(categoryId: String, uri: Uri) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                categoryRepository.updateCategoryImage(categoryId, uri)
                loadCategories()
            } catch (e: Exception) {
                _isLoading.value = false
            }
        }
    }
}
