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
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {

    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClient {
        return createSupabaseClient(
            supabaseUrl = "https://hrcbnzqyjxqnpmjlcvdg.supabase.co",
            supabaseKey = "sb_publishable_abfW_-HeMZTitwCmcduRBA_mZY0GfF-"
        ) {
            install(Postgrest)
            install(Storage)
        }
    }
}