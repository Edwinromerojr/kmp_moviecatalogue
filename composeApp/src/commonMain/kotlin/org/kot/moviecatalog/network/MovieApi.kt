package org.kot.moviecatalog.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import org.kot.moviecatalog.network.datamodel.RemoteMovie
import org.kot.moviecatalog.network.datamodel.RemoteMovieDB
import org.kot.moviecatalog.network.datamodel.RemoteTv
import org.kot.moviecatalog.network.datamodel.RemoteTvDB

class MovieApi(val httpClient: HttpClient) {

    companion object {
        private const val BASE_URL = "https://api.themoviedb.org/3"
        const val BASE_POSTER_PATH_URL = "https://image.tmdb.org/t/p/w500"

        private  const val TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI3ZDBkMWFlYWQ1YTM2ZDdjMzFkODI1Nzc3MzBhNjkxYSIsIm5iZiI6MTc2MzcwOTQyMS4xMDA5OTk4LCJzdWIiOiI2OTIwMTFlZDU1MjI4Nzg2NGFjMmQyMTciLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.4A6ci6WgPUbNSH8ii-oNwwjAch6yHR7-iL4Gg0zeFm4"
    }

    suspend fun getMovie(): RemoteMovieDB {
        return httpClient.get("$BASE_URL/discover/movie") {
                header("Authorization", "Bearer $TOKEN")
        }.body()
    }

    suspend fun getMovieById(id: Long): RemoteMovie {
        return httpClient.get("$BASE_URL/movie/$id"){
            header("Authorization", "Bearer $TOKEN")
        }.body()
    }

    suspend fun getTv(): RemoteTvDB {
        return httpClient.get("$BASE_URL/discover/tv") {
                header("Authorization", "Bearer $TOKEN")
        }.body()
    }

    suspend fun getTvById(id: Long): RemoteTv {
        return httpClient.get("$BASE_URL/tv/$id"){
            header("Authorization", "Bearer $TOKEN")
        }.body()
    }
}