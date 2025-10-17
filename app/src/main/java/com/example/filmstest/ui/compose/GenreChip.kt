package com.example.filmstest.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.filmstest.ui.theme.AppColors
import com.example.filmstest.ui.theme.AppDimensions
import com.example.filmstest.utils.SafeExecutor

@Composable
fun GenreChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = if (isSelected) AppColors.AccentYellow else Color.Transparent,
                shape = RoundedCornerShape(AppDimensions.ChipCornerRadius)
            )
            .clickable { 
                SafeExecutor.safeExecute("GenreChip") {
                    onClick()
                }
            }
            .padding(vertical = 10.dp, horizontal = AppDimensions.PaddingMedium),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Normal,
            color = if (isSelected) Color.Black else Color.Unspecified
        )
    }
}
