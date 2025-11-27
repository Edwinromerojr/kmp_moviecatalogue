package org.kot.moviecatalog.ui.movie

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.kot.moviecatalog.common.componentScope
import org.kot.moviecatalog.ui.movie.model.MovieEvent
import org.kot.moviecatalog.ui.movie.model.MovieState
import org.kot.moviecatalog.usecase.GetMoviesUseCase

class MovieComponent(
    context: ComponentContext,
    private val getMoviesUseCase: GetMoviesUseCase,
    private val goToDetail: (Long) -> Unit
): ComponentContext by context {

    companion object : KoinComponent {
        fun factory(
            context: ComponentContext,
            goToDetail: (Long) -> Unit
        ): MovieComponent {
            return MovieComponent(
                context = context,
                getMoviesUseCase = get(),
                goToDetail = goToDetail
            )
        }
    }

    private val scope = componentScope()

    private val _uiState: MutableStateFlow<MovieState> = MutableStateFlow(MovieState())
    val uiState: StateFlow<MovieState> = _uiState

    init {
        fetchMovies()
    }

    fun onEvent(event: MovieEvent) {
        when (event) {
            is MovieEvent.OnMovieClicked -> {
                goToDetail(event.id)
            }
        }
    }

    private fun fetchMovies() {
        scope.launch {
            _uiState.update { uiState -> uiState.copy(isLoading = true) }
            val movieResponses = getMoviesUseCase.execute()
            _uiState.update { uiState ->
                uiState.copy(
                    movies = movieResponses,
                    isLoading = false
                )
            }
        }
    }
}