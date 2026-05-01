package com.ElOuedUniv.maktaba.presentation.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun OnboardingView(onStartClicked: () -> Unit) {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to Maktaba!")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val sharedPref = context.getSharedPreferences("MaktabaPrefs", Context.MODE_PRIVATE)
            with(sharedPref.edit()) {
                putBoolean("hasCompletedOnboarding", true)
                apply()
            }
            onStartClicked()
        }) {
            Text("Start")
        }
    }
}
