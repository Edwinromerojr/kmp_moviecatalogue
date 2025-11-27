package org.kot.moviecatalog.model

data class TvModel (
    val id: Long = 0L,
    val overview: String = "",
    val posterPath: String = "",
    val name: String = "",
    val voteAverage: Double = 0.0,
    val voteCount: Double = 0.0,
)