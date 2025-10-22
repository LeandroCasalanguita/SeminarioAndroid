package com.example.seminario.ddl.Data


import com.example.seminario.ddl.Model.Juego
import javax.inject.Inject

class JuegoRepository @Inject constructor(
    private val juegoDataSource: JuegoDataSource
) {
    suspend fun getJuego(id: Int) = juegoDataSource.getJuego(id)

    suspend fun getJuegos(
        genres: String? = null,
        platforms: String? = null,
        ordering: String? = null
    ): JuegoResponse? = juegoDataSource.getJuegos(genres, platforms, ordering)
}