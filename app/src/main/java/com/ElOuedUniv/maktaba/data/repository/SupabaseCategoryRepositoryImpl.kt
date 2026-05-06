package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.local.LocalMaktabaSeeds
import com.ElOuedUniv.maktaba.data.model.Category
import com.ElOuedUniv.maktaba.data.remote.SupabaseConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseCategoryRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient?,
    private val config: SupabaseConfig
) : CategoryRepository {

    private var cachedCategories: List<Category> = LocalMaktabaSeeds.categories()

    override suspend fun getAllCategories(): List<Category> {
        val client = supabaseClient
        if (!config.isConfigured || client == null) {
            return cachedCategories
        }

        return runCatching {
            client
                .from(SupabaseConfig.CATEGORIES_TABLE)
                .select {
                    order(column = "name", order = Order.ASCENDING)
                }
                .decodeList<Category>()
        }.getOrElse {
            cachedCategories
        }.also { categories ->
            cachedCategories = if (categories.isEmpty()) LocalMaktabaSeeds.categories() else categories
        }
    }

    override fun getCategoryById(id: String): Category? {
        return cachedCategories.find { it.id == id }
    }
}
