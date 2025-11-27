package org.kot.moviecatalog.ui.detailmovie.model

sealed interface DetailMovieEvent {

    data object OnBack : DetailMovieEvent
}