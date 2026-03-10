package com.ElOuedUniv.maktaba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.ElOuedUniv.maktaba.data.repository.BookRepositoryImpl
import com.ElOuedUniv.maktaba.data.repository.CategoryRepositoryImpl
import com.ElOuedUniv.maktaba.domain.usecase.GetBooksUseCase
import com.ElOuedUniv.maktaba.domain.usecase.GetCategoriesUseCase
import com.ElOuedUniv.maktaba.presentation.viewmodel.BookViewModel
import com.ElOuedUniv.maktaba.presentation.viewmodel.CategoryViewModel
import com.ElOuedUniv.maktaba.presentation.view.BookListView
import com.ElOuedUniv.maktaba.presentation.view.CategoryListView


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val bookRepository = BookRepositoryImpl()
        val getBooksUseCase = GetBooksUseCase(bookRepository)
        val bookViewModel = BookViewModel(getBooksUseCase)
        val categoryRepository = CategoryRepositoryImpl()
        val getCategoriesUseCase = GetCategoriesUseCase(categoryRepository)
        val categoryViewModel = CategoryViewModel(getCategoriesUseCase)

        setContent {

                var showCategories by remember { mutableStateOf(false) }

                if (showCategories) {

                    CategoryListView(
                        viewModel = categoryViewModel,
                        onBackClick = { showCategories = false }
                    )
                } else {
                    BookListView(
                        viewModel = bookViewModel,
                        onCategoriesClick = { showCategories = true }
                    )
                }

        }
    }
    private fun enableEdgeToEdge() {
    }
}


