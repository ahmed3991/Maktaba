package com.ElOuedUniv.maktaba.data.di

import android.util.Log
import com.ElOuedUniv.maktaba.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {

    private const val TAG = "SupabaseModule"

    @Provides
    @Singleton
    fun provideSupabaseProvider(): SupabaseProvider {
        val url = BuildConfig.SUPABASE_URL.trim()
        val key = BuildConfig.SUPABASE_ANON_KEY.trim()

        if (url.isBlank() || key.isBlank()) {
            Log.e(
                TAG,
                "Supabase configuration is missing. Define SUPABASE_URL and SUPABASE_ANON_KEY in local.properties. Remote features will be disabled."
            )
            return SupabaseProvider()
        }

        return runCatching {
            createSupabaseClient(
                supabaseUrl = url,
                supabaseKey = key
            ) {
                install(Postgrest)
                install(Storage)
            }
        }.fold(
            onSuccess = { client ->
                SupabaseProvider(client = client, isConfigured = true)
            },
            onFailure = { throwable ->
                Log.e(
                    TAG,
                    "Failed to initialize Supabase. Remote features will be disabled.",
                    throwable
                )
                SupabaseProvider()
            }
        )
    }
}
