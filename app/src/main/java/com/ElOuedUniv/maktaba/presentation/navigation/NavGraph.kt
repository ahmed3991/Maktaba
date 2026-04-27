package com.ElOuedUniv.maktaba.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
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
    startDestination: String,
    navController: NavHostController = rememberNavController()
) {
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
            val refreshFallback = remember { mutableStateOf(false) }
            val refreshTrigger by navController.currentBackStackEntry
                ?.savedStateHandle
                ?.getStateFlow("book_added", false)
                ?.collectAsState()
                ?: refreshFallback

            BookListView(
                onCategoriesClick = { navController.navigate(Screen.CategoryList.route) },
                onAddBookClick = { navController.navigate(Screen.AddBook.route) },
                refreshTrigger = refreshTrigger,
                onRefreshHandled = {
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("book_added", false)
                },
                onBookClick = { isbn -> 
                    navController.navigate(Screen.BookDetail.createRoute(isbn))
                }
            )
        }
        
        composable(Screen.BookDetail.route) {
            BookDetailView(onBackClick = { navController.popBackStack() })
        }
        
        composable(Screen.CategoryList.route) {
            CategoryListView(onBackClick = { navController.popBackStack() })
        }
        
        composable(Screen.AddBook.route) {
            AddBookView(
                onBackClick = { navController.popBackStack() },
                onBookAdded = {
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("book_added", true)
                }
            )
        }
    }
}
