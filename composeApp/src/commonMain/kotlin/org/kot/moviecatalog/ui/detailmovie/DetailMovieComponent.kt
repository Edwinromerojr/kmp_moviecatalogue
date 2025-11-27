package org.kot.moviecatalog.ui.detailmovie

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.kot.moviecatalog.common.componentScope
import org.kot.moviecatalog.ui.detailmovie.model.DetailMovieEvent
import org.kot.moviecatalog.ui.detailmovie.model.DetailMovieState
import org.kot.moviecatalog.usecase.GetMovieByIdUseCase

class DetailMovieComponent(
    context: ComponentContext,
    private val id: Long,
    private val getMovieByIdUseCase: GetMovieByIdUseCase,
    private val goBack: () -> Unit
): ComponentContext by context {

    private val _uiState: MutableStateFlow<DetailMovieState> = MutableStateFlow(DetailMovieState())
    val uiState: StateFlow<DetailMovieState> = _uiState.asStateFlow()

    private val scope = componentScope()

    companion object : KoinComponent {
        fun factory(
            context: ComponentContext,
            id: Long,
            goBack: () -> Unit
        ): DetailMovieComponent {
            return DetailMovieComponent(
                context = context,
                id = id,
                getMovieByIdUseCase = get(),
                goBack = goBack
            )
        }
    }

    init {
        fetchDetail()
    }

    fun onEvent(event: DetailMovieEvent) {
        when (event) {
            DetailMovieEvent.OnBack -> {
                goBack()
            }
        }
    }

    private fun fetchDetail() {
        scope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val movie = getMovieByIdUseCase.execute(id)
            _uiState.update {
                it.copy(
                    movie = movie,
                    isLoading = false
                )
            }
        }
    }
}