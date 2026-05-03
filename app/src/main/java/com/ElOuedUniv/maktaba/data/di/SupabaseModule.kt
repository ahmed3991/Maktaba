package com.ElOuedUniv.maktaba.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.status.SessionSource
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import jakarta.inject.Singleton
import io.github.jan.supabase.storage.Storage

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {
    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClient {
        return createSupabaseClient(
            supabaseUrl = "https://jehslnyycdpkqwytaauu.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImplaHNsbnl5Y2Rwa3F3eXRhYXV1Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzczOTY2NzMsImV4cCI6MjA5Mjk3MjY3M30.picTTiO7GaWI6CTeKeOOUQdeo0gZKCuzAUqhIDUeU3U"
        ) {
            install(Postgrest)
            install(Storage)
        }
    }
}