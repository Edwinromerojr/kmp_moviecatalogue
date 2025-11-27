package org.kot.moviecatalog.ui.tv.model

sealed interface TvEvent {

    data class OnTvClicked(val id: Long) : TvEvent
}