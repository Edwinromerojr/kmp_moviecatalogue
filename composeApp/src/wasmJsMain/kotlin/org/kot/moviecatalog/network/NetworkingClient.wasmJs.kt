package org.kot.moviecatalog.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js

actual fun getHttpClient(): HttpClient = createHttpClient(Js)