package com.example.seminario.ddl.Data

import android.util.Log
import com.example.seminario.ddl.Model.Juego
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

private const val key = "e8f31fe7c6834a9899aab496ce35e1bf"

class JuegoDataSource @Inject constructor(
    private val juegoApi: JuegoApi
) {

    suspend fun getJuego(id: Int): Juego? = withContext(Dispatchers.IO) {
        val response: Response<JuegoDTO> = juegoApi.getJuego(id, key)
        response.body()?.toJuego()
    }

    suspend fun getJuegos(
        genres: String? = null,
        platforms: String? = null,
        ordering: String? = null
    ): JuegoResponse? = withContext(Dispatchers.IO) {
        val safeGenres = genres?.takeIf { it.isNotBlank() }
        val safePlatforms = platforms?.takeIf { it.isNotBlank() }
        val safeOrdering = ordering?.takeIf { it.isNotBlank() }

        Log.d("JuegoDataSource", "Llamando a API con genres=$safeGenres, platforms=$safePlatforms, ordering=$safeOrdering")

        val response = juegoApi.getJuegos(
            apiKey = key,
            genres = safeGenres,
            platforms = safePlatforms,
            ordering = safeOrdering
        )

        if (response.isSuccessful) {
            response.body()
        } else {
            Log.e("JuegoDataSource", "Error: ${response.code()} - ${response.message()}")
            null
        }
    }
}