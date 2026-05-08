package com.ElOuedUniv.maktaba.data.repository

<<<<<<< HEAD
import android.net.Uri
=======
import com.ElOuedUniv.maktaba.R
>>>>>>> TP4
import com.ElOuedUniv.maktaba.data.model.Category
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor() : CategoryRepository {

    private val _categoriesList = listOf(
        Category(
            id = "1",
            name = "Programming",
            description = "Books about software development and coding",
<<<<<<< HEAD
            imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&q=80&w=400"
=======
            iconRes = R.drawable.img_programming
>>>>>>> TP4
        ),
        Category(
            id = "2",
            name = "Algorithms",
            description = "Books about algorithms and data structures",
<<<<<<< HEAD
            imageUrl = "https://images.unsplash.com/photo-1504384308090-c894fdcc538d?auto=format&fit=crop&q=80&w=400"
=======
            iconRes = R.drawable.img_algorithms
>>>>>>> TP4
        ),
        Category(
            id = "3",
            name = "Databases",
            description = "Books about database design and management",
<<<<<<< HEAD
            imageUrl = "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&q=80&w=400"
=======
            iconRes = R.drawable.img_databases
        ),
        Category(
            id = "4",
            name = "Mobile Development",
            description = "Books about Android and mobile app development",
            iconRes = R.drawable.img_mobile
        ),
        Category(
            id = "5",
            name = "Artificial Intelligence",
            description = "Books about AI, machine learning, and data science",
            iconRes = R.drawable.img_ai
>>>>>>> TP4
        )
    )

    private val categoriesFlow = MutableSharedFlow<List<Category>>(replay = 1).apply {
        tryEmit(_categoriesList)
    }

    override fun getAllCategories(): Flow<List<Category>> = flow {
        delay(2000)
        emitAll(categoriesFlow)
    }

    override fun getCategoryById(id: String): Category? {
        return _categoriesList.find { it.id == id }
    }
<<<<<<< HEAD

    // ✅ إضافة الدالة الناقصة
    override suspend fun updateCategoryImage(categoryId: String, imageUri: Uri): String {
        return "" // ما تشتغل لأن DataModule يستخدم SupabaseCategoryRepositoryImpl
    }
}
=======
}
>>>>>>> TP4
