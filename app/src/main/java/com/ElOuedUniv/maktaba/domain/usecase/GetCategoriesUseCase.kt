package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.model.Category
import com.ElOuedUniv.maktaba.data.repository.CategoryRepository

class GetCategoriesUseCase(private val categoryRepository: CategoryRepository) {
    operator fun invoke(): List<Category> {
        // ⭐ Bonus 3: ترتيب الأصناف أبجدياً
        return categoryRepository.getAllCategories().sortedBy { it.name }
    }
}
