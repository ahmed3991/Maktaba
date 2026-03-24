package com.ElOuedUniv.maktaba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.ElOuedUniv.maktaba.presentation.theme.MaktabaTheme
import com.ElOuedUniv.maktaba.presentation.view.BookListView
import com.ElOuedUniv.maktaba.presentation.view.CategoryListView
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity - Entry point of the application
 * Sets up the MVVM architecture and displays the BookListScreen
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaktabaTheme {
                var showCategories by remember { mutableStateOf(false) }

                if (showCategories) {
                    CategoryListView(
                        onBackClick = { showCategories = false }
                    )
                } else {
                    BookListView(
                        onCategoriesClick = { showCategories = true }
                    )
                }
            }
        }
    }
}
