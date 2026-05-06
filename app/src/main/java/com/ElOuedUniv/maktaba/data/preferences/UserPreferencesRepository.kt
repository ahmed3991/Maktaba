package com.ElOuedUniv.maktaba.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "maktaba_preferences")

class UserPreferencesRepository @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    private object Keys {
        val hasCompletedOnboarding = booleanPreferencesKey("has_completed_onboarding")
    }

    val hasCompletedOnboarding: Flow<Boolean> = context.dataStore.data.map { preferences: Preferences ->
        preferences[Keys.hasCompletedOnboarding] ?: false
    }

    suspend fun setCompletedOnboarding(completed: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[Keys.hasCompletedOnboarding] = completed
        }
    }
}
