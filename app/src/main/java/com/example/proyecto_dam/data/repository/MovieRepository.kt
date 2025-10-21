// com/example/proyecto_dam/data/repository/MovieRepository.kt
package com.example.proyecto_dam.data.repository

import com.example.proyecto_dam.data.model.Movie
import com.example.proyecto_dam.data.remote.MovieApiService
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val apiService: MovieApiService,
    private val apiKey: String
) {
    suspend fun getNowPlayingMovies(): List<Movie> {
        return apiService.getNowPlayingMovies(apiKey).results
    }
}