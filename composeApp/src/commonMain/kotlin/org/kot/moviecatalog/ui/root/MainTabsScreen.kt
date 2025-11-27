package org.kot.moviecatalog.ui.root

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.kot.moviecatalog.navigation.MainTabsComponent
import org.kot.moviecatalog.ui.movie.MovieScreen
import org.kot.moviecatalog.ui.tv.TvScreen

@Composable
fun MainTabsScreen(component: MainTabsComponent) {
    val childSlot = component.child.subscribeAsState()
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = childSlot.value.child?.instance is MainTabsComponent.MainTabsChild.Movie,
                    onClick = {
                        component.selectedTab(MainTabsComponent.Tab.MOVIE)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Movie,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text(text = "Movie")
                    }
                )
                NavigationBarItem(
                    selected = childSlot.value.child?.instance is MainTabsComponent.MainTabsChild.Tv,
                    onClick = {
                        component.selectedTab(MainTabsComponent.Tab.TV)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Tv,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text(text = "Tv Show")
                    }
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            when (val ch = childSlot.value.child?.instance) {
                is MainTabsComponent.MainTabsChild.Movie -> MovieScreen(ch.component)
                is MainTabsComponent.MainTabsChild.Tv -> TvScreen(ch.component)
                else -> {}
            }
        }
    }
}