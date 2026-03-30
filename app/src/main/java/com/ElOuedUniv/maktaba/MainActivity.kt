package com.ElOuedUniv.maktaba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ElOuedUniv.maktaba.presentation.view.MainScreen
import com.ElOuedUniv.maktaba.presentation.book.BookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bookViewModel = BookViewModel(this) // ✅ تمرير context

        setContent {
            MainScreen(bookViewModel = bookViewModel)
        }
    }
}