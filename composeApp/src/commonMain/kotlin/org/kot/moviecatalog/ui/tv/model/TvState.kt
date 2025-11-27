package org.kot.moviecatalog.ui.tv.model

import org.kot.moviecatalog.model.TvModel

data class TvState(
    val tvs: List<TvModel> = emptyList(),
    val isLoading: Boolean = false
)
