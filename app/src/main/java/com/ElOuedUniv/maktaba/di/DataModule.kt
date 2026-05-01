package com.ElOuedUniv.maktaba.di

import com.ElOuedUniv.maktaba.data.repository.BookRepository
import com.ElOuedUniv.maktaba.data.repository.BookRepositoryImpl
import com.ElOuedUniv.maktaba.data.repository.CategoryRepository
import com.ElOuedUniv.maktaba.data.repository.CategoryRepositoryImpl
import com.ElOuedUniv.maktaba.data.repository.SupabaseBookRepositoryImpl
import com.ElOuedUniv.maktaba.data.repository.SupabaseCategoryRepositoryImpl
import io.github.jan.supabase.SupabaseClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import android.content.Context
import javax.inject.Singleton

/**
 * Hilt Module for providing DATA layer dependencies.
 *
 * @Module tells Hilt that this class contributes to the dependency graph.
 * @InstallIn(SingletonComponent::class) means these dependencies live for
 * the entire lifetime of the application (singleton scope).
 *
 * This module provides REPOSITORY IMPLEMENTATIONS:
 * - When something asks for BookRepository → Hilt provides BookRepositoryImpl
 * - When something asks for CategoryRepository → Hilt provides CategoryRepositoryImpl
 */
@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    /**
     * Provides the BookRepository implementation.
     *
     * @Provides tells Hilt HOW to create an instance of BookRepository.
     * @Singleton ensures only ONE instance is created and reused everywhere.
     *
     * This replaces the manual: val bookRepository = BookRepositoryImpl()
     * that we had in MainActivity.
     *
     * @return A singleton instance of BookRepositoryImpl as BookRepository
     */
    @Provides
    @Singleton
    fun provideBookRepository(
        supabaseClient: SupabaseClient,
        @ApplicationContext context: Context
    ): BookRepository {
        return SupabaseBookRepositoryImpl(supabaseClient, context)
    }

    /**
     * Provides the CategoryRepository implementation.
     *
     * @Provides tells Hilt HOW to create an instance of CategoryRepository.
     * @Singleton ensures only ONE instance is created and reused everywhere.
     *
     * @return A singleton instance of CategoryRepositoryImpl as CategoryRepository
     */
    @Provides
    @Singleton
    fun provideCategoryRepository(supabaseClient: SupabaseClient): CategoryRepository {
        return SupabaseCategoryRepositoryImpl(supabaseClient)
    }
}
