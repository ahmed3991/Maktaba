package com.ElOuedUniv.maktaba.data.repository

import com.ElOuedUniv.maktaba.data.model.Category
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class SupabaseCategoryRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : CategoryRepository {

    override fun getAllCategories(): List<Category> {
        return runBlocking {
            try {
                supabaseClient.from("categories").select().decodeList<Category>()
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
    }

    override fun getCategoryById(id: String): Category? {
        return runBlocking {
            try {
                supabaseClient.from("categories").select {
                    filter {
                        eq("id", id)
                    }
                }.decodeSingleOrNull<Category>()
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }

    override suspend fun addCategory(category: Category) {
        try {
            supabaseClient.from("categories").insert(category)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
