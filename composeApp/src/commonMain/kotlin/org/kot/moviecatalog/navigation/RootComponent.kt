package org.kot.moviecatalog.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DelicateDecomposeApi
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import kotlinx.serialization.Serializable
import org.kot.moviecatalog.ui.detailmovie.DetailMovieComponent

class RootComponent(context: ComponentContext) : ComponentContext by context {

    val navigation = StackNavigation<RootScreen>()

    val childStack = childStack(
        source = navigation,
        initialConfiguration = RootScreen.MainTabs,
        childFactory = ::createChild,
        serializer = RootScreen.serializer(),
        key = "Root",
        handleBackButton = true
    )

    @OptIn(DelicateDecomposeApi::class)
    private fun createChild(screen: RootScreen, context: ComponentContext): RootChild {
        return when (screen) {
            is RootScreen.MainTabs -> {
                val component = MainTabsComponent(
                    context = context,
                    goToDetail = { id ->
                        navigation.push(RootScreen.DetailMovie(id))
                    }
                )
                RootChild.MainTabs(component)
            }

            is RootScreen.DetailMovie -> {
                val component = DetailMovieComponent.factory(
                    context,
                    screen.id,
                    goBack = {
                        navigation.pop()
                    }
                )
                RootChild.DetailMovie(component)
            }
        }
    }

    @Serializable
    sealed class RootScreen {
        @Serializable
        data object MainTabs : RootScreen()
        @Serializable
        data class DetailMovie(val id: Long) : RootScreen()
    }

    sealed class RootChild {
        data class MainTabs(val component: MainTabsComponent) : RootChild()
        data class DetailMovie(val component: DetailMovieComponent) : RootChild()
    }
}