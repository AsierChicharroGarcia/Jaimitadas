package com.example.appsimpson001.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CharacterDto(
    val _id: String,
val name: String,
val description: String? = null,
val price: String? = null,
val category: String? = null,

@Json(name = "imagen") val portraitPath: String? = null
)
