package com.ElOuedUniv.maktaba.data.di

import io.github.jan.supabase.SupabaseClient

data class SupabaseProvider(
    val client: SupabaseClient? = null,
    val isConfigured: Boolean = false
)
