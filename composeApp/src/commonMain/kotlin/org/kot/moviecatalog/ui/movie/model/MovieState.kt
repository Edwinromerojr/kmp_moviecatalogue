package org.kot.moviecatalog.ui.movie.model

import org.kot.moviecatalog.model.MovieModel

data class MovieState(
    val movies: List<MovieModel> = emptyList(),
    val isLoading: Boolean = false
)
