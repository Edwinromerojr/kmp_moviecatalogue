package org.kot.moviecatalog.ui.tv

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import org.kot.moviecatalog.model.MovieModel
import org.kot.moviecatalog.model.TvModel
import org.kot.moviecatalog.ui.movie.MovieComponent
import org.kot.moviecatalog.ui.movie.MovieItem
import org.kot.moviecatalog.ui.movie.model.MovieEvent
import org.kot.moviecatalog.ui.tv.model.TvEvent

@Composable
fun TvScreen(component: TvComponent) {
    val uiState by component.uiState.collectAsStateWithLifecycle()

    Box {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize().padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.tvs) { tv ->
                TvItem(tv, onClicked = {
                    component.onEvent(TvEvent.OnTvClicked(tv.id))
                })
            }
        }
        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}

@Composable
fun TvItem(tv: TvModel, onClicked: () -> Unit) {
    Box(modifier = Modifier.clip(RoundedCornerShape(16.dp)).clickable{ onClicked() }) {
        AsyncImage(
            model = tv.posterPath,
            contentDescription = tv.name,
            modifier = Modifier.fillMaxWidth().height(300.dp)
        )
        Text(
            text = tv.name,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.BottomStart)
                .padding(horizontal = 8.dp, vertical = 16.dp)
                .background(Color.Black)
                .padding(6.dp)
        )
    }
}