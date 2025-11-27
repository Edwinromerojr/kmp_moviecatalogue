package org.kot.moviecatalog.model

data class MovieModel (
    val id: Long = 0L,
    val overview: String = "",
    val posterPath: String = "",
    val title: String = "",
    val voteAverage: Double = 0.0,
    val voteCount: Double = 0.0,
)