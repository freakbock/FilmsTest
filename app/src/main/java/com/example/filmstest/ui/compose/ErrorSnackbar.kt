package com.example.filmstest.ui.compose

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
import com.example.filmstest.ui.theme.AppStrings
import com.example.filmstest.utils.SafeExecutor

@Composable
fun ErrorSnackbar(
    message: String,
    onRetry: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppDimensions.PaddingSmall),
            colors = CardDefaults.cardColors(containerColor = AppColors.ErrorBackground),
            shape = RoundedCornerShape(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppDimensions.PaddingMedium),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
                
                TextButton(
                    onClick = {
                        SafeExecutor.safeExecute("ErrorSnackbar") {
                            onRetry()
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = AppColors.AccentYellow
                    )
                ) {
                    Text(
                        text = AppStrings.RETRY_BUTTON,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
