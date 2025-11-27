package org.kot.moviecatalog.di

import io.ktor.client.HttpClient
import org.koin.dsl.module
import org.kot.moviecatalog.network.MovieApi
import org.kot.moviecatalog.network.getHttpClient

val networkModule = module {
    single<HttpClient> {
        getHttpClient()
    }

    single<MovieApi> {
        MovieApi(get())
    }
}