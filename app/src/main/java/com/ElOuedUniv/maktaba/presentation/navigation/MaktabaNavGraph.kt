package com.ElOuedUniv.maktaba.presentation.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ElOuedUniv.maktaba.presentation.view.AddBookView
import com.ElOuedUniv.maktaba.presentation.view.BookDetailsView
import com.ElOuedUniv.maktaba.presentation.view.BookListView
import com.ElOuedUniv.maktaba.presentation.view.CategoryListView
import com.ElOuedUniv.maktaba.presentation.view.OnboardingView

@Composable
fun MaktabaNavGraph(
    startDestination: String,
    onCompleteOnboarding: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Onboarding.route) {
            OnboardingView(
                onStartClick = {
                    onCompleteOnboarding()
                    navController.navigate(Screen.BookList.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.BookList.route) {
            BookListView(
                onBookClick = { isbn ->
                    navController.navigate(Screen.BookDetails.createRoute(isbn))
                },
                onAddBookClick = {
                    navController.navigate(Screen.AddBook.route)
                },
                onCategoriesClick = {
                    navController.navigate(Screen.Categories.route)
                }
            )
        }

        composable(Screen.Categories.route) {
            CategoryListView(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.AddBook.route) {
            AddBookView(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.BookDetails.route,
            arguments = listOf(navArgument("isbn") { type = NavType.StringType })
        ) { backStackEntry ->
            val isbn = Uri.decode(backStackEntry.arguments?.getString("isbn").orEmpty())
            BookDetailsView(
                isbn = isbn,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
