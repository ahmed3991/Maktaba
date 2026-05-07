package com.ElOuedUniv.maktaba.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Book(
    @SerialName("isbn") val isbn: String,
    @SerialName("title") val title: String,
    @SerialName("nb_page") val nbPages: Int = 0,
    @SerialName("image_url") val imageUrl: String? = null
)
