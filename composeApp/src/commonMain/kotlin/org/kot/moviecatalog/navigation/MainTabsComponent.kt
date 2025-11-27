package org.kot.moviecatalog.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.slot.SlotNavigation
import com.arkivanov.decompose.router.slot.childSlot
import com.arkivanov.decompose.router.slot.navigate
import org.kot.moviecatalog.ui.movie.MovieComponent
import org.kot.moviecatalog.ui.tv.TvComponent

class MainTabsComponent(context: ComponentContext, private val goToDetail: (Long) -> Unit): ComponentContext by context {

    enum class Tab {
        MOVIE, TV
    }

    private val selectedTab = SlotNavigation<Tab>()

    val child = childSlot(
        source = selectedTab,
        serializer = null,
        initialConfiguration = {
            Tab.MOVIE
        },
        childFactory = ::createMainTabsChild,
        key = "MainTabs"
    )

    fun selectedTab(tab: Tab){
        selectedTab.navigate { tab }
    }

    private fun createMainTabsChild(tab: Tab, context: ComponentContext): MainTabsChild {
        return when (tab) {
            Tab.MOVIE -> {
                val component = MovieComponent.factory(
                    context = context,
                    goToDetail = goToDetail
                )
                MainTabsChild.Movie(
                    component
                )
            }

            Tab.TV -> {
                val component = TvComponent.factory(
                    context = context,
                    goToDetail = goToDetail
                )
                MainTabsChild.Tv(
                    component
                )
            }
        }
    }

    sealed class MainTabsChild {
        class Movie(val component: MovieComponent) : MainTabsChild()
        class Tv(val component: TvComponent) : MainTabsChild()
    }
}