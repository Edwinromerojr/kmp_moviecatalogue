package org.kot.moviecatalog.usecase

import org.kot.moviecatalog.model.MovieModel
import org.kot.moviecatalog.repository.MovieRepository

class GetMoviesUseCase(private val movieRepository: MovieRepository) {

    suspend fun execute(): List<MovieModel> {
        return movieRepository.getMovies()
    }
}