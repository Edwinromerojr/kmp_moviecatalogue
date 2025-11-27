package org.kot.moviecatalog.repository

import org.kot.moviecatalog.model.TvModel
import org.kot.moviecatalog.network.MovieApi

class TvRepositoryImpl(private val movieApi: MovieApi): TvRepository {
    override suspend fun getTvs(): List<TvModel> {
        return try {
            val response = movieApi.getTv()
            val tvs = response.results
            tvs.map { tv ->
                TvModel(
                    id = tv.id,
                    overview = tv.overview,
                    posterPath = MovieApi.BASE_POSTER_PATH_URL + tv.posterPath,
                    name = tv.name,
                    voteAverage = tv.voteAverage,
                    voteCount = tv.voteCount
                )
            }
        } catch (ex: Exception) {
            emptyList()
        }
    }
}