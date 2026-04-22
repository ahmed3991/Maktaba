package com.ElOuedUniv.maktaba.presentation.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    data object Onboarding : Screen("onboarding")
    data object BookList : Screen("book_list")
    data object Categories : Screen("categories")
    data object AddBook : Screen("add_book")
    data object BookDetails : Screen("book_details/{isbn}") {
        fun createRoute(isbn: String): String {
            return "book_details/${Uri.encode(isbn)}"
        }
    }
}
