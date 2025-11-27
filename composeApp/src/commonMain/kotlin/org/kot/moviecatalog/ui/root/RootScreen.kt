package org.kot.moviecatalog.ui.root

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.kot.moviecatalog.navigation.RootComponent
import org.kot.moviecatalog.ui.detailmovie.DetailMovieScreen

@Composable
fun RootScreen(rootComponent: RootComponent) {
    val childStack = rootComponent.childStack.subscribeAsState()

    Children(stack = childStack.value){ child ->
        when (val ch = child.instance) {
            is RootComponent.RootChild.MainTabs -> MainTabsScreen(ch.component)
            is RootComponent.RootChild.DetailMovie -> DetailMovieScreen(ch.component)
        }
    }
}