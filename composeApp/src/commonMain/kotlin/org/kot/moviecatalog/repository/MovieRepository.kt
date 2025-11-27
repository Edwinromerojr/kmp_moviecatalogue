package org.kot.moviecatalog.repository

import org.kot.moviecatalog.model.MovieModel

interface MovieRepository {

    suspend fun getMovies(): List<MovieModel>

    suspend fun getMovieById(id: Long): MovieModel?
}