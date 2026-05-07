package com.ElOuedUniv.maktaba.presentation.book

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.ElOuedUniv.maktaba.data.model.Book


@Composable
fun BookCard(
    book: Book,
    onBookClick: (Int) -> Unit // تأكدي أن المعرف في الكلاس عندك Int وليس String
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth() // أضيفيها ليأخذ الكتاب مساحة العمود في الشبكة
            .clickable { onBookClick(book.id) },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            // 1. عرض صورة الكتاب
            Image(
                painter = rememberAsyncImagePainter(book.imageUrl),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp), // زيدي الطول قليلاً ليظهر الغلاف بوضوح
                contentScale = ContentScale.Crop // لجعل الصورة تملأ المساحة بشكل جميل
            )

            // 2. معلومات الكتاب تحت الصورة
            Column(modifier = Modifier.padding(8.dp)) {

                Text(
                    text = book.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1 // لكي لا يخرب العنوان الطويل شكل البطاقة
                )
                Text(
                    text = "ISBN: ${book.isbn}",
                    style = MaterialTheme.typography.bodySmall
                )

                // حالة القراءة (يمكنكِ تعديلها لتكون متغيرة لاحقاً)
                Text(
                    text = "Reading",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}