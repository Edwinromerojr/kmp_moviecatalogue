package org.kot.moviecatalog.usecase

import org.kot.moviecatalog.model.TvModel
import org.kot.moviecatalog.repository.TvRepository

class GetTvsUseCase(private val tvRepository: TvRepository) {

    suspend fun execute(): List<TvModel> {
        return tvRepository.getTvs()
    }
}