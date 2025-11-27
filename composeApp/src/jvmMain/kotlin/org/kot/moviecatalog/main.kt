package org.kot.moviecatalog

import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.decompose.extensions.compose.lifecycle.LifecycleController
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import org.kot.moviecatalog.common.init
import org.kot.moviecatalog.navigation.RootComponent
import org.kot.moviecatalog.ui.root.RootScreen
import javax.swing.SwingUtilities

fun main() {
    init()
    application {
        val windowsState = rememberWindowState()
        val lifecycle = LifecycleRegistry()

        val rootComponent = runOnUiThread {
            RootComponent(DefaultComponentContext(lifecycle))
        }

        Window(
            onCloseRequest = ::exitApplication,
            title = "MovieCatalog",
        ) {
            LifecycleController(
                lifecycle,
                windowState = windowsState,
                windowInfo = LocalWindowInfo.current
            )
            App(rootComponent)
        }
    }
}

internal fun <T> runOnUiThread(block: () -> T): T {
    if (SwingUtilities.isEventDispatchThread()){
        return block()
    }

    var error: Throwable? = null
    var result: T? = null

    SwingUtilities.invokeAndWait {
        try {
            result = block()
        } catch (e: Throwable) {
            error = e
        }
    }

    error?.also { throw it }

    return result as T
}