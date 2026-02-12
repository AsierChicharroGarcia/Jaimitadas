package com.example.appsimpson001.data.repository

import com.example.appsimpson001.data.model.CharacterDto
import com.example.appsimpson001.data.remote.ProductosApi

class SimpsonsRepository(
    private val api: ProductosApi
) {
    suspend fun getCharacters(page: Int = 1): List<CharacterDto> =
        api.getCharacters(page).results
}