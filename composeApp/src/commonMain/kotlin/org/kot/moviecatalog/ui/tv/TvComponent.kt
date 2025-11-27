package org.kot.moviecatalog.ui.tv

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.kot.moviecatalog.common.componentScope
import org.kot.moviecatalog.ui.tv.model.TvEvent
import org.kot.moviecatalog.ui.tv.model.TvState
import org.kot.moviecatalog.usecase.GetTvsUseCase

class TvComponent(
    context: ComponentContext,
    private val getTvsUseCase: GetTvsUseCase,
    private val goToDetail: (Long) -> Unit
) : ComponentContext by context {

    companion object : KoinComponent {
        fun factory(
            context: ComponentContext,
            goToDetail: (Long) -> Unit
        ) : TvComponent {
            return TvComponent(
                context = context,
                getTvsUseCase = get(),
                goToDetail = goToDetail
            )
        }
    }

    private val scope = componentScope()

    private val _uiState: MutableStateFlow<TvState> = MutableStateFlow(TvState())
    val uiState: StateFlow<TvState> = _uiState.asStateFlow()

    init {
        fetchTvs()
    }

    fun onEvent(event: TvEvent) {
        when (event) {
            is TvEvent.OnTvClicked -> {
                goToDetail(event.id)
            }
        }
    }

    private fun fetchTvs() {
        scope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val tvResponses = getTvsUseCase.execute()
            _uiState.update {
                it.copy(
                    tvs = tvResponses,
                    isLoading = false
                )
            }
        }
    }
}