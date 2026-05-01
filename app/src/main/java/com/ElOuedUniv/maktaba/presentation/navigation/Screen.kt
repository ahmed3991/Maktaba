package com.ElOuedUniv.maktaba.presentation.navigation

sealed class Screen(val route: String) {
    data object Onboarding : Screen("onboarding")
    data object BookList : Screen("book_list")
    data object BookDetail : Screen("book_detail/{isbn}") {
        fun createRoute(isbn: String) = "book_detail/$isbn"
    }
    data object CategoryList : Screen("category_list")
    data object AddBook : Screen("add_book")
}
