package org.kot.moviecatalog.network.datamodel

import kotlinx.serialization.Serializable

@Serializable
data class RemoteTvDB (
    val page: Int =0,
    val results: List<RemoteTv> = emptyList()
)