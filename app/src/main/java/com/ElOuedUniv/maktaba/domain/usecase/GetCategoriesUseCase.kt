package com.ElOuedUniv.maktaba.domain.usecase

import com.ElOuedUniv.maktaba.data.repository.CategoryRepository
import com.ElOuedUniv.maktaba.data.model.Category


class GetCategoriesUseCase(
    private val categoryRepository: CategoryRepository
) {

    operator fun invoke(): List<Category> {
        return categoryRepository.getAllCategories().sortedBy { it.name }
    }

}


