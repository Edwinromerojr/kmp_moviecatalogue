package org.kot.moviecatalog.common

import org.koin.core.context.startKoin
import org.kot.moviecatalog.di.networkModule
import org.kot.moviecatalog.di.repositoryModule
import org.kot.moviecatalog.di.useCaseModule

fun init() {
    startKoin {
        modules(networkModule, repositoryModule, useCaseModule)
    }
}