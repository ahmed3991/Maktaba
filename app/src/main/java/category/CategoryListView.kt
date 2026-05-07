
package  com.ElOuedUniv.maktaba.presentation.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListView(
    onCategoryClick: (Int) -> Unit
) {
    // قائمة تجريبية للتصنيفات حتى نربطها بالبيانات لاحقاً
    val categories = listOf("برمجة", "روايات", "تاريخ", "علوم")

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("تصنيفات الكتب") })
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .clickable { /* هنا نضع الانتقال لاحقاً */ },
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = category,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }
        }
    }
}