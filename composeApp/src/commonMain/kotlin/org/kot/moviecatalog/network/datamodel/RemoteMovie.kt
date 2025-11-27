package org.kot.moviecatalog.network.datamodel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteMovie(
    val id: Long = 0L,
    val overview: String = "",
    @SerialName("poster_path")
    val posterPath: String = "",
    val title: String = "",
    @SerialName("vote_average")
    val voteAverage: Double = 0.0,
    @SerialName("vote_count")
    val voteCount: Double = 0.0,
)
