package com.ElOuedUniv.maktaba.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ElOuedUniv.maktaba.data.preferences.UserPreferencesRepository
import com.ElOuedUniv.maktaba.presentation.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userPreferencesRepository.hasCompletedOnboarding.collect { completed ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        startDestination = if (completed) {
                            Screen.BookList.route
                        } else {
                            Screen.Onboarding.route
                        }
                    )
                }
            }
        }
    }

    fun completeOnboarding() {
        _uiState.update {
            it.copy(
                isLoading = false,
                startDestination = Screen.BookList.route
            )
        }
        viewModelScope.launch {
            userPreferencesRepository.setCompletedOnboarding(true)
        }
    }
}
