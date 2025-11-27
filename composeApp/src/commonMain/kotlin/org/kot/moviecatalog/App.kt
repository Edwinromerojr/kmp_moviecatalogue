package org.kot.moviecatalog

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import moviecatalog.composeapp.generated.resources.Res
import moviecatalog.composeapp.generated.resources.compose_multiplatform
import org.kot.moviecatalog.navigation.RootComponent
import org.kot.moviecatalog.ui.root.RootScreen

@Composable
@Preview
fun App(component: RootComponent) {
    RootScreen(component)
}