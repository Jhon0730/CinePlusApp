package com.example.proyecto_dam.data.model

import com.squareup.moshi.Json

// 🔹 Clase que representa la respuesta completa de la API (lista de películas)
data class MovieResponse(
    val results: List<Movie>
)

// 🔹 Clase que representa una película individual
data class Movie(
    val id: Int,
    val title: String, // título de la película
    @Json(name = "poster_path") val posterPath: String?, // URL parcial del póster
    @Json(name = "release_date") val releaseDate: String?, // fecha de estreno
    @Json(name = "vote_average") val voteAverage: Double // puntuación
) {
    // 🔹 Método auxiliar que construye la URL completa del póster
    fun getPosterUrl(): String {
        return "https://image.tmdb.org/t/p/w500${posterPath ?: ""}"
    }
}
