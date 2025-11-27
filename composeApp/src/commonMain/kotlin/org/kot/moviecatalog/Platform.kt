package org.kot.moviecatalog

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform