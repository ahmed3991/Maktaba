package com.ElOuedUniv.maktaba.data.model

<<<<<<< HEAD
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Book(
    @SerialName("isbn")
    val isbn: String,
    @SerialName("title")
    val title: String,
    @SerialName("nb_pages")
    val nbPages: Int,
    @SerialName("image_url")
    val imageUrl: String? = null,
    @SerialName("is_finished")
    val isFinished: Boolean = false
=======
data class Book(
    val isbn: String,
    val title: String,
    val nbPages: Int,
    val imageUrl: String? = null
>>>>>>> TP4
)