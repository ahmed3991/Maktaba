package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.model.Category
import com.ElOuedUniv.maktaba.domain.usecase.GetCategoriesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    // حالة تخزين قائمة الفئات
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories

    // حالة التحميل (لإظهار دائرة الانتظار في الواجهة)
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _isLoading.value = true // بدء التحميل
            try {
                // استدعاء الـ Use Case لجلب البيانات من الـ Repository
                val categoryList = getCategoriesUseCase()
                _categories.value = categoryList
            } catch (e: Exception) {
                // في حال حدوث خطأ، نترك القائمة فارغة أو نتعامل مع الخطأ
                _categories.value = emptyList()
            } finally {
                _isLoading.value = false // إنهاء حالة التحميل في كل الأحوال
            }
        }
    }
}