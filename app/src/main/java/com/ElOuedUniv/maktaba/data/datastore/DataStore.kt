package com.ElOuedUniv.maktaba.data.datastore


import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "settings")

object OnboardingPreferences {
    val HAS_COMPLETED = booleanPreferencesKey("has_completed_onboarding")
}