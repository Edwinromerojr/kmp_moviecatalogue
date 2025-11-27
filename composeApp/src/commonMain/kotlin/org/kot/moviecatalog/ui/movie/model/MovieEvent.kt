package org.kot.moviecatalog.ui.movie.model

sealed interface MovieEvent {

    data class  OnMovieClicked(val id: Long): MovieEvent
}