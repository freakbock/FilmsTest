package com.example.filmstest.ui.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.fragment.app.Fragment
import androidx.compose.runtime.collectAsState
import com.example.filmstest.data.model.Film
import com.example.filmstest.ui.compose.*
import com.example.filmstest.ui.viewmodel.FilmsListViewModel
import com.example.filmstest.ui.theme.AppStrings
import com.example.filmstest.ui.theme.AppDimensions
import com.example.filmstest.utils.DataFormatter
import com.example.filmstest.utils.SafeExecutor
import com.example.filmstest.MainActivity
import org.koin.androidx.viewmodel.ext.android.viewModel

class FilmsListFragment : Fragment() {
    
    private val viewModel: FilmsListViewModel by viewModel()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d("FilmsListFragment", "onCreateView started")
        Log.d("FilmsListFragment", "ViewModel: $viewModel")
        
        return ComposeView(requireContext()).apply {
            setContent {
                MaterialTheme {
                    FilmsListScreen(
                        viewModel = viewModel,
                        onFilmClick = { film ->
                            SafeExecutor.safeExecute("FilmsListFragment") {
                                (requireActivity() as? MainActivity)?.navigateToFilmDetails(film)
                            }
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmsListScreen(
    viewModel: FilmsListViewModel,
    onFilmClick: (Film) -> Unit
) {
    Log.d("FilmsListScreen", "Composable started")
    val uiState by viewModel.uiState.collectAsState()
    Log.d("FilmsListScreen", "UI State: isLoading=${uiState.isLoading}, films=${uiState.films.size}, error=${uiState.error}")
    
    Column(modifier = Modifier.fillMaxSize()) {
        FilmsTopAppBar()
        
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding()
            ) {
                if (uiState.isLoading) {
                    LoadingIndicator()
                } else if (uiState.error != null) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Text(
                                text = AppStrings.FILMS_TITLE,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = AppDimensions.PaddingSmall, start = AppDimensions.PaddingMedium)
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Text(
                                text = AppStrings.GENRES_TITLE,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = AppDimensions.PaddingSmall, start = AppDimensions.PaddingMedium)
                            )
                        }
                        
                        item {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                            uiState.genres.forEach { genre ->
                                GenreChip(
                                    text = DataFormatter.capitalizeFirstLetter(genre),
                                    isSelected = uiState.selectedGenre == genre,
                                    onClick = { 
                                        SafeExecutor.safeExecute("FilmsListScreen") {
                                            viewModel.selectGenre(genre)
                                        }
                                    }
                                )
                            }
                            }
                        }
                        
                        item {
                            Text(
                                text = AppStrings.FILMS_TITLE,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = AppDimensions.PaddingMedium, bottom = AppDimensions.PaddingSmall, start = AppDimensions.PaddingMedium)
                            )
                        }
                        
                        val chunkedFilms = uiState.filteredFilms.chunked(2)
                        items(chunkedFilms) { rowFilms ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(AppDimensions.PaddingMedium)
                            ) {
                                rowFilms.forEach { film ->
                                    FilmCard(
                                        film = film,
                                        onClick = { onFilmClick(film) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (rowFilms.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
        
        uiState.error?.let { error ->
            ErrorSnackbar(
                message = error,
                onRetry = { viewModel.retry() },
                onDismiss = { viewModel.clearError() }
            )
        }
    }
}
