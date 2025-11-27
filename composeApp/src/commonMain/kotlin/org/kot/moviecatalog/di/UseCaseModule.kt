package org.kot.moviecatalog.di

import org.koin.dsl.module
import org.kot.moviecatalog.usecase.GetMovieByIdUseCase
import org.kot.moviecatalog.usecase.GetMoviesUseCase
import org.kot.moviecatalog.usecase.GetTvsUseCase

val useCaseModule = module {
    single<GetMoviesUseCase> {
        GetMoviesUseCase(get())
    }

    single<GetTvsUseCase> {
        GetTvsUseCase(get())
    }

    single<GetMovieByIdUseCase> {
        GetMovieByIdUseCase(get())
    }
}