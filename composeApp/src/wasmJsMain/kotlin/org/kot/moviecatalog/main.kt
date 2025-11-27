package org.kot.moviecatalog

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import org.kot.moviecatalog.common.init
import org.kot.moviecatalog.navigation.RootComponent
import org.kot.moviecatalog.ui.root.RootScreen

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    init()
    val lifecycle = LifecycleRegistry()
    val rootComponent = RootComponent (
        DefaultComponentContext(lifecycle)
    )
    ComposeViewport {
        App(rootComponent)
    }
}