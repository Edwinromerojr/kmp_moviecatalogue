package org.kot.moviecatalog.repository

import org.kot.moviecatalog.model.TvModel

interface TvRepository {

    suspend fun getTvs(): List<TvModel>
}