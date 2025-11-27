package org.kot.moviecatalog.repository

import org.kot.moviecatalog.model.MovieModel
import org.kot.moviecatalog.network.MovieApi

class MovieRepositoryImpl(private val movieApi: MovieApi) : MovieRepository {
    override suspend fun getMovies(): List<MovieModel> {
        return try {
            val response = movieApi.getMovie()
            val movies = response.results
            movies.map { movie ->
                MovieModel(
                    id = movie.id,
                    overview = movie.overview,
                    posterPath = MovieApi.BASE_POSTER_PATH_URL + movie.posterPath,
                    title = movie.title,
                    voteAverage = movie.voteAverage,
                    voteCount = movie.voteCount
                )
            }
        } catch ( ex: Exception) {
            emptyList()
        }
    }

    override suspend fun getMovieById(id: Long): MovieModel? {
        return try {
            val movie = movieApi.getMovieById(id)
            MovieModel(
                id = movie.id,
                title = movie.title,
                overview = movie.overview,
                posterPath = MovieApi.BASE_POSTER_PATH_URL + movie.posterPath,
                voteCount = movie.voteCount,
                voteAverage = movie.voteAverage
            )
        } catch (ex: Exception) {
            null
        }
    }
}