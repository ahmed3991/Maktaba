package com.ElOuedUniv.maktaba.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ElOuedUniv.maktaba.presentation.book.AddBookScreen
import com.ElOuedUniv.maktaba.presentation.book.BookDetailScreen
import com.ElOuedUniv.maktaba.presentation.book.BookListView
import com.ElOuedUniv.maktaba.presentation.screens.CategoryListScreen
import com.ElOuedUniv.maktaba.presentation.screens.OnboardingView

@Composable
fun NavGraph(navController: NavHostController, startDestination: String) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = Screen.Onboarding.route) {
            OnboardingView(
                onStartClicked = {
                    navController.navigate(Screen.BookList.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = Screen.BookList.route) {
            BookListView(
                onBookClick = { isbn ->
                    navController.navigate(Screen.BookDetail.createRoute(isbn))
                },
                onCategoriesClick = {
                    navController.navigate(Screen.CategoryList.route)
                },
                onAddBookClick = {
                    navController.navigate(Screen.AddBook.route)
                }
            )
        }

        composable(
            route = Screen.BookDetail.route,
            arguments = listOf(navArgument("isbn") { type = NavType.StringType })
        ) { backStackEntry ->
            val isbn = backStackEntry.arguments?.getString("isbn") ?: ""
            BookDetailScreen(
                isbn = isbn,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(route = Screen.CategoryList.route) {
            CategoryListScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = Screen.AddBook.route) {
            AddBookScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
