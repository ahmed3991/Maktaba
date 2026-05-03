package com.ElOuedUniv.maktaba.presentation.navigation

import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.remember
import com.ElOuedUniv.maktaba.presentation.book.BookViewModel
import androidx.compose.ui.platform.LocalContext
import com.ElOuedUniv.maktaba.data.OnboardingPreferences
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ElOuedUniv.maktaba.presentation.book.BookListView
import com.ElOuedUniv.maktaba.presentation.book.add.AddBookView
import com.ElOuedUniv.maktaba.presentation.book.detail.BookDetailView
import com.ElOuedUniv.maktaba.presentation.category.CategoryListView
import com.ElOuedUniv.maktaba.presentation.onboarding.OnboardingView

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val onboardingPreferences = remember { OnboardingPreferences(context) }

    val hasCompleted by onboardingPreferences.hasCompletedOnboarding
        .collectAsState(initial = null)

    if (hasCompleted == null) return

    val startDestination = if (hasCompleted == true)
        Screen.BookList.route
    else
        Screen.Onboarding.route

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Onboarding.route) {
            OnboardingView(
                onNavigateToLibrary = {
                    navController.navigate(Screen.BookList.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.BookList.route) {
            val bookViewModel: BookViewModel = hiltViewModel()
            BookListView(
                onCategoriesClick = { navController.navigate(Screen.CategoryList.route) },
                onAddBookClick = { navController.navigate(Screen.AddBook.route) },
                onBookClick = { isbn ->
                    navController.navigate(Screen.BookDetail.createRoute(isbn))
                },
                viewModel = bookViewModel
            )
        }

        composable(Screen.AddBook.route) {
            val parentEntry = remember(it) {
                navController.getBackStackEntry(Screen.BookList.route)
            }
            val bookViewModel: BookViewModel = hiltViewModel(parentEntry)
            AddBookView(
                onBackClick = {
                    bookViewModel.loadBooks()
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.BookDetail.route) { backStackEntry ->
            val isbn = backStackEntry.arguments?.getString("isbn") ?: ""
            BookDetailView(
                isbn = isbn,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.CategoryList.route) {
            CategoryListView(onBackClick = { navController.popBackStack() })
        }


    }
}