package com.ElOuedUniv.maktaba.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.ElOuedUniv.maktaba.data.datastore.OnboardingPreferences
import com.ElOuedUniv.maktaba.data.datastore.dataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class OnboardingRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {

    suspend fun saveCompleted() {
        context.dataStore.edit {
            it[OnboardingPreferences.HAS_COMPLETED] = true
        }
    }

    fun readCompleted(): Flow<Boolean> {
        return context.dataStore.data.map {
            it[OnboardingPreferences.HAS_COMPLETED] ?: false
        }
    }
}