package com.example.filmstest.ui.compose

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import com.example.filmstest.ui.theme.AppColors
import com.example.filmstest.ui.theme.AppStrings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmsTopAppBar(
    modifier: Modifier = Modifier
) {
    CenterAlignedTopAppBar(
        title = { 
            Text(
                text = AppStrings.FILMS_TITLE,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = AppColors.PrimaryBlue,
            titleContentColor = Color.White
        ),
        modifier = modifier
    )
}
