package com.ElOuedUniv.maktaba.data.model

<<<<<<< HEAD
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    @SerialName("image_url")
    val imageUrl: String? = null
=======
data class Category(
    val id: String,
    val name: String,
    val description: String,
    val iconRes: Int = 0
>>>>>>> TP4
)