package com.example.filmstest.ui.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import com.example.filmstest.R
import com.example.filmstest.data.model.Film
import com.example.filmstest.ui.theme.AppDimensions
import com.example.filmstest.ui.theme.AppStrings
import com.example.filmstest.utils.DataFormatter
import com.example.filmstest.utils.SafeExecutor

@Composable
fun FilmCard(
    film: Film,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable { 
                SafeExecutor.safeExecute("FilmCard") {
                    onClick()
                }
            }
            .padding(AppDimensions.PaddingSmall),
        verticalArrangement = Arrangement.spacedBy(AppDimensions.PaddingSmall)
    ) {
        AsyncImage(
            model = film.image_url,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(AppDimensions.FilmCardHeight)
                .clip(RoundedCornerShape(AppDimensions.CornerRadius)),
            contentScale = ContentScale.Crop,
            error = painterResource(id = R.drawable.plug),
            placeholder = painterResource(id = R.drawable.plug)
        )
        
        Text(
            text = DataFormatter.formatFilmTitle(film),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
