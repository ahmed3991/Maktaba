package com.ElOuedUniv.maktaba.presentation.viewmodel

import com.ElOuedUniv.maktaba.presentation.navigation.Screen

data class MainUiState(
    val isLoading: Boolean = true,
    val startDestination: String = Screen.Onboarding.route
)
