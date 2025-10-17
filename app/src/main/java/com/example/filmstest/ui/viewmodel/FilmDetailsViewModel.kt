package com.example.filmstest.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.filmstest.data.model.Film
import com.example.filmstest.ui.theme.AppStrings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class FilmDetailsUiState(
    val isLoading: Boolean = false,
    val film: Film? = null,
    val error: String? = null
)

class FilmDetailsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FilmDetailsUiState())
    val uiState: StateFlow<FilmDetailsUiState> = _uiState.asStateFlow()

    fun setFilm(film: Film) {
        try {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                film = film,
                error = null
            )
        } catch (e: Exception) {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                film = null,
                error = AppStrings.FILM_LOADING_ERROR
            )
        }
    }
}
