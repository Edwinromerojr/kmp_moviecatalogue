package org.kot.moviecatalog.network.datamodel

import kotlinx.serialization.Serializable

@Serializable
data class RemoteMovieDB (
    val page: Int =0,
    val results: List<RemoteMovie> = emptyList()
)