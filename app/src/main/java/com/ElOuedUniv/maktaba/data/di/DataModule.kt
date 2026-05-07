package com.ElOuedUniv.maktaba.data.di

import com.ElOuedUniv.maktaba.data.repository.BookRepository
import com.ElOuedUniv.maktaba.data.repository.CategoryRepository
import com.ElOuedUniv.maktaba.data.repository.SupabaseBookRepositoryImpl
import com.ElOuedUniv.maktaba.data.repository.SupabaseCategoryRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    // 📚 Book Repository
    @Provides
    @Singleton
    fun provideBookRepository(
        supabase: SupabaseClient
    ): BookRepository {
        return SupabaseBookRepositoryImpl(supabase)
    }

    // 📂 Category Repository
    @Provides
    @Singleton
    fun provideCategoryRepository(
        supabase: SupabaseClient
    ): CategoryRepository {
        return SupabaseCategoryRepositoryImpl(supabase)
    }
}