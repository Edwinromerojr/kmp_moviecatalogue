package org.kot.moviecatalog.usecase

import org.kot.moviecatalog.model.MovieModel
import org.kot.moviecatalog.repository.MovieRepository

class GetMovieByIdUseCase(
    private val movieRepository: MovieRepository
) {

    suspend fun execute(id: Long): MovieModel? {
        return movieRepository.getMovieById(id)
    }
}