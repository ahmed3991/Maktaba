package com.ElOuedUniv.maktaba.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.preferences.OnboardingPreferencesRepository
import com.ElOuedUniv.maktaba.presentation.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val onboardingPreferencesRepository: OnboardingPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            onboardingPreferencesRepository.hasCompletedOnboarding.collect { hasCompleted ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        startDestination = if (hasCompleted) {
                            Screen.BookList.route
                        } else {
                            Screen.Onboarding.route
                        }
                    )
                }
            }
        }
    }
}
