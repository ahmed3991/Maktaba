package com.ElOuedUniv.maktaba.data.repository


import com.ElOuedUniv.maktaba.data.model.Category
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SupabaseCategoryRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> = flow {

        try {
            val categories = supabase
                .from("categories")
                .select()
                .decodeList<Category>()
            emit(categories)
        } catch (e: Exception) {
            e.printStackTrace()
            emit(emptyList())
        }
    }

    override suspend fun getCategoryById(id: String): Category? {

        return try {
            supabase
                .from("categories")
                .select {
                    filter { eq("id", id) }
                }
                .decodeSingleOrNull<Category>()
        } catch (e: Exception) {
            null
        }
    }
}