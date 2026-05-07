package com.ElOuedUniv.maktaba.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {
    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClient {
        return createSupabaseClient(
            supabaseUrl = "https://dcvqkegioflqzqrhddnd.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImRjdnFrZWdpb2ZscXpxcmhkZG5kIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzY5NjU5MTUsImV4cCI6MjA5MjU0MTkxNX0.s4XAyHs5HCHoKKFw_qqyokH77AUYgNveGBbfAvSPPcs"
        ) {
            install(Postgrest)
            install(Storage)
        }
    }
}