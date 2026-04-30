package com.ElOuedUniv.maktaba.data.di

import android.net.http.HttpResponseCache.install
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import jakarta.inject.Singleton
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {
    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClient {
        return createSupabaseClient(
            supabaseUrl = "https://awxnixvwprffgazppfhi.supabase.co/",
            supabaseKey = "sb_publishable_uQDN5ubgJISpjNTBZuM6Mw_GMl-tzRR"
        ) {
            install(Postgrest)
            install(Storage)
        }
    }
}
