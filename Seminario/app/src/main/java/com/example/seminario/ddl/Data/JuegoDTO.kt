package com.example.seminario.ddl.Data

import com.example.seminario.ddl.Model.Juego
import com.google.gson.annotations.SerializedName

data class JuegoDTO(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val nombre: String,
    @SerializedName("slug") val slug: String,
    @SerializedName("rating") val rating: Double,
    @SerializedName("background_image") val imagen: String?,
    @SerializedName("description_raw") val descripcion: String?
) {
    fun toJuego(): Juego {
        return Juego(
            id = id,
            nombre = nombre,
            slug = slug,
            rating = rating,
            imagen = imagen ?: "",
            descripcion = descripcion ?: ""
        )
    }
}
