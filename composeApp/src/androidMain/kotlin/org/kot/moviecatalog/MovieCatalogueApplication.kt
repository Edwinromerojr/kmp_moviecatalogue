package org.kot.moviecatalog

import android.app.Application
import org.kot.moviecatalog.common.init

class MovieCatalogueApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        init()
    }
}