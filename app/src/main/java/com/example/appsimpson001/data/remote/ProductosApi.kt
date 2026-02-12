    package com.example.appsimpson001.data.remote

    import com.example.appsimpson001.data.model.CharacterDto
    import com.example.appsimpson001.data.model.PagedResponse
    import retrofit2.http.GET
    import retrofit2.http.Query

    interface ProductosApi {

        @GET("products")
        suspend fun getCharacters(
            @Query("page") page: Int
        ): PagedResponse
    }