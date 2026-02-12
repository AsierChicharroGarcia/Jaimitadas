package com.example.appsimpson001.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PagedResponse(
    val page: Int,
    val per_page: Int,
    val total: Int,
    val total_pages: Int,
    @Json(name = "results") val results: List<CharacterDto>
)