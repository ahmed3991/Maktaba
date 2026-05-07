package com.ElOuedUniv.maktaba.data.repository

import android.content.Context
import android.net.Uri
import com.ElOuedUniv.maktaba.data.model.Category
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.util.UUID
import javax.inject.Inject

class SupabaseCategoryRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient,
    @ApplicationContext private val context: Context
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> = flow {
        val categories = supabaseClient.postgrest["categories"].select().decodeList<Category>()
        emit(categories)
    }

    override fun getCategoryById(id: String): Category? = null

    override suspend fun updateCategoryImage(categoryId: String, imageUri: Uri): String {
        // قراءة الصورة
        val mimeType = context.contentResolver.getType(imageUri) ?: "image/jpeg"
        val extension = when (mimeType) {
            "image/png" -> "png"
            "image/webp" -> "webp"
            else -> "jpg"
        }
        val bytes = context.contentResolver.openInputStream(imageUri)?.use {
            it.readBytes()
        } ?: throw Exception("Failed to read image")

        // رفع الصورة
        val fileName = "categories/${UUID.randomUUID()}.$extension"
        supabaseClient.storage.from("book-covers").upload(fileName, bytes) {
            upsert = true
        }
        val imageUrl = supabaseClient.storage.from("book-covers").publicUrl(fileName)

        // تحديث الـ DB
        supabaseClient.postgrest["categories"].update(
            buildJsonObject { put("image_url", imageUrl) }
        ) {
            filter { eq("id", categoryId) }
        }

        return imageUrl
    }
}