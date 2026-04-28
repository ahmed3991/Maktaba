package com.ElOuedUniv.maktaba.data.repository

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
            imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&q=80&w=300"
        ),
        Category(
            id = "2",
            name = "Mobile Development",
            description = "Build amazing apps for Android and iOS",
            imageUrl = "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?auto=format&fit=crop&q=80&w=300"
        ),
        Category(
            id = "3",
            name = "Web Development",
            description = "Modern frontend and backend technologies",
            imageUrl = "https://images.unsplash.com/photo-1547658719-da2b51169166?auto=format&fit=crop&q=80&w=300"
        ),
        Category(
            id = "4",
            name = "Algorithms",
            description = "Master data structures and problem solving",
            imageUrl = "https://images.unsplash.com/photo-1504639725590-34d0984388bd?auto=format&fit=crop&q=80&w=300"
        ),
        Category(
            id = "5",
            name = "Artificial Intelligence",
            description = "Machine learning and neural networks",
            imageUrl = "https://images.unsplash.com/photo-1677442136019-21780ecad995?auto=format&fit=crop&q=80&w=300"
        ),
        Category(
            id = "6",
            name = "Databases",
            description = "Relational and NoSQL database management",
            imageUrl = "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&q=80&w=300"
        )
    )

    private val categoriesFlow = MutableSharedFlow<List<Category>>(replay = 1).apply {
        tryEmit(_categoriesList)
    }
    
    override fun getAllCategories(): Flow<List<Category>> = flow {
        delay(1000) // Simulate delay
        emitAll(categoriesFlow)
    }

    override fun getCategoryById(id: String): Category? {
        return _categoriesList.find { it.id == id }
    }
}
