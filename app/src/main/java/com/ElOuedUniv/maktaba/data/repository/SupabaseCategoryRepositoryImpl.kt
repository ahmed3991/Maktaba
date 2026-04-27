package com.ElOuedUniv.maktaba.data.repository

import android.util.Log
import com.ElOuedUniv.maktaba.data.di.SupabaseProvider
import com.ElOuedUniv.maktaba.data.model.Category
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import javax.inject.Inject

class SupabaseCategoryRepositoryImpl @Inject constructor(
    private val supabaseProvider: SupabaseProvider
) : CategoryRepository {

    private val supabaseClient get() = supabaseProvider.client

    companion object {
        private const val TAG = "SupabaseCategoryRepo"
    }

    override fun getAllCategories(): Flow<List<Category>> = flow {
        if (supabaseClient == null) {
            Log.w(TAG, "Supabase is not configured. Returning an empty category list.")
            emit(emptyList())
            return@flow
        }
        emit(fetchCategories())
    }

    override suspend fun getCategoryById(id: String): Category? {
        if (supabaseClient == null) {
            Log.w(TAG, "Supabase is not configured. Category details are unavailable.")
            return null
        }
        return fetchCategories().firstOrNull { it.id == id }
    }

    private suspend fun fetchCategories(): List<Category> {
        val rows = runCatching {
            supabaseClient!!.postgrest["categories"]
                .select()
                .decodeList<SupabaseCategoryRow>()
        }.getOrElse { throwable ->
            Log.e(TAG, "Failed to fetch categories from Supabase.", throwable)
            emptyList()
        }

        return rows.mapNotNull { row ->
            val id = row.id?.trim().orEmpty()
            val name = row.name?.trim().orEmpty()
            val description = row.description?.trim().orEmpty()

            if (id.isBlank() || name.isBlank()) {
                null
            } else {
                Category(
                    id = id,
                    name = name,
                    description = description.ifBlank { "No description available" },
                    iconRes = row.iconRes ?: android.R.drawable.ic_menu_agenda
                )
            }
        }
    }
}

@Serializable
private data class SupabaseCategoryRow(
    val id: String? = null,
    val name: String? = null,
    val description: String? = null,
    val iconRes: Int? = null
)
