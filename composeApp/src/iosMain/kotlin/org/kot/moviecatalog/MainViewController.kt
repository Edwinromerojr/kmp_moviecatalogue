package org.kot.moviecatalog

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import org.kot.moviecatalog.common.init
import org.kot.moviecatalog.navigation.RootComponent

fun MainViewController() = ComposeUIViewController(
    configure = {
        init()
    }
) {
    val rootComponent = remember {
        RootComponent(DefaultComponentContext(LifecycleRegistry()))
    }
    App(rootComponent)
}