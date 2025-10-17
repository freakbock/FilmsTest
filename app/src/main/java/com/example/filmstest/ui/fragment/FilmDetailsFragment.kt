package com.example.filmstest.ui.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.fragment.app.Fragment
import androidx.compose.runtime.collectAsState
import coil.compose.AsyncImage
import com.example.filmstest.data.model.Film
import com.example.filmstest.ui.compose.*
import com.example.filmstest.ui.viewmodel.FilmDetailsViewModel
import com.example.filmstest.ui.theme.AppStrings
import com.example.filmstest.ui.theme.AppDimensions
import com.example.filmstest.ui.theme.AppColors
import com.example.filmstest.utils.DataFormatter
import com.example.filmstest.utils.SafeExecutor
import org.koin.androidx.viewmodel.ext.android.viewModel

class FilmDetailsFragment : Fragment() {

    private val viewModel: FilmDetailsViewModel by viewModel()
    private var film: Film? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SafeExecutor.safeExecute("FilmDetailsFragment") {
            film = arguments?.getParcelable("film")
        } ?: run { film = null }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                MaterialTheme {
                    FilmDetailsScreen(
                        viewModel = viewModel,
                        film = film,
                        onBackClick = {
                            SafeExecutor.safeExecute("FilmDetailsFragment") {
                                requireActivity().onBackPressedDispatcher.onBackPressed()
                            }
                        }
                    )
                }
            }
        }
    }

    companion object {
        fun newInstance(film: Film): FilmDetailsFragment {
            return FilmDetailsFragment().apply {
                arguments = Bundle().apply {
                    putParcelable("film", film)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDetailsScreen(
    viewModel: FilmDetailsViewModel,
    film: Film?,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(film) {
        SafeExecutor.safeExecute("FilmDetailsScreen") {
            film?.let { viewModel.setFilm(it) }
        }
    }
    
    if (uiState.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            LoadingIndicator()
        }
    } else {
        uiState.film?.let { film ->
            Column(modifier = Modifier.fillMaxSize()) {
                FilmDetailsTopAppBar(
                    title = film.name,
                    onBackClick = {
                        SafeExecutor.safeExecute("FilmDetailsScreen") {
                            onBackClick()
                        }
                    }
                )
                
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .navigationBarsPadding()
                        .padding(bottom = AppDimensions.PaddingLarge)
                ) {
                
                Column(
                    modifier = Modifier.padding(AppDimensions.PaddingMedium),
                    verticalArrangement = Arrangement.spacedBy(AppDimensions.PaddingMedium)
                ) {
                    AsyncImage(
                        model = film.image_url,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppDimensions.FilmImageHeight)
                    )
                    
                    Text(
                        text = DataFormatter.formatFilmTitle(film),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Text(
                        text = DataFormatter.formatFilmGenresAndYear(film),
                        style = MaterialTheme.typography.titleMedium,
                        color = AppColors.TextSecondary
                    )
                    
                    if (film.rating != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(AppDimensions.PaddingSmall)
                        ) {
                            Text(
                                text = DataFormatter.formatRating(film.rating),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.PrimaryBlue
                            )
                            Text(
                                text = AppStrings.KINOPOISK,
                                style = MaterialTheme.typography.titleMedium,
                                color = AppColors.PrimaryBlue
                            )
                        }
                    }
                    
                    Text(
                        text = DataFormatter.formatFilmDescription(film),
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                    )
                }
            }
        }
        } ?: run {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(AppDimensions.PaddingMedium)
                ) {
                    Text(
                        text = AppStrings.FILM_NOT_FOUND,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                    Button(onClick = {
                        SafeExecutor.safeExecute("FilmDetailsScreen") {
                            onBackClick()
                        }
                    }) {
                        Text(AppStrings.BACK_BUTTON)
                    }
                }
            }
        }
    }
}
