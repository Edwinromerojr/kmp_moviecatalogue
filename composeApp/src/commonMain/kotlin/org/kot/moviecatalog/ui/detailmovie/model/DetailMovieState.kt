package org.kot.moviecatalog.ui.detailmovie.model

import org.kot.moviecatalog.model.MovieModel

data class DetailMovieState(
    val movie: MovieModel? = null,
    val isLoading: Boolean = false
) {
}