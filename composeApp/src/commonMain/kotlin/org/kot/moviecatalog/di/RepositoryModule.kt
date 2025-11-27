package org.kot.moviecatalog.di

import org.koin.dsl.bind
import org.koin.dsl.module
import org.kot.moviecatalog.repository.MovieRepository
import org.kot.moviecatalog.repository.MovieRepositoryImpl
import org.kot.moviecatalog.repository.TvRepository
import org.kot.moviecatalog.repository.TvRepositoryImpl

val repositoryModule = module {
    single {
        MovieRepositoryImpl(get())
    }.bind<MovieRepository>()

    single {
        TvRepositoryImpl(get())
    }.bind<TvRepository>()
}