package org.kot.moviecatalog.ui.detailmovie

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.kot.moviecatalog.model.MovieModel
import org.kot.moviecatalog.ui.detailmovie.model.DetailMovieEvent
import org.kot.moviecatalog.ui.detailmovie.model.DetailMovieState

@Composable
fun DetailMovieScreen(component: DetailMovieComponent) {
    val uiState by component.uiState.collectAsStateWithLifecycle()

    Scaffold { scaffoldPadding ->
        DetailMovieScreenContent(
            uiState = uiState,
            modifier = Modifier.padding(scaffoldPadding),
            goBack = {
                component.onEvent(DetailMovieEvent.OnBack)
            }
        )
    }
}

@Composable
fun DetailMovieScreenContent(uiState: DetailMovieState, modifier: Modifier = Modifier, goBack: () -> Unit) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Icon(
            imageVector = Icons.AutoMirrored.Default.ArrowBack,
            contentDescription = null,
            modifier = Modifier.clickable {
                goBack()
            }
        )

        if (uiState.movie != null) {
            AsyncImage(
                model = uiState.movie.posterPath,
                contentDescription = uiState.movie.title
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = uiState.movie.title,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = uiState.movie.overview,
                color = Color.Black,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, Color.Black, RoundedCornerShape(16))
                    .padding(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Vote Average")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = uiState.movie.voteAverage.toString())
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Vote Count")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = uiState.movie.voteCount.toString())
                }
            }
        } else {
            Text("Something is wrong!")
        }
    }
}

@Preview
@Composable
fun DetailPreviewScreen() {
    DetailMovieScreenContent(
        uiState = DetailMovieState(
            movie = MovieModel(
                title = "Sample title",
                overview = "Sample lorem ipsum dqwegferrbgvd",
                posterPath = "",
                voteCount = 5.0,
                voteAverage = 10.0,
                id = 0L
            )
        ),
        goBack = {

        }
    )
}