package com.example.seminario.ddl.Data

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface JuegoApi {
    @GET("games/{id}")
    suspend fun getJuego(
        @Path("id") id: Int,
        @Query("key") apiKey: String
    ): Response<JuegoDTO>

    @GET("games")
    suspend fun getJuegos(
        @Query("key") apiKey: String,
        @Query("genres") genres: String? = null,
        @Query("platforms") platforms: String? = null,
        @Query("ordering") ordering: String? = null
    ): Response<JuegoResponse>
}