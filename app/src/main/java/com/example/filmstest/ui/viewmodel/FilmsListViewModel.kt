package com.example.filmstest.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.filmstest.data.model.Film
import com.example.filmstest.data.repository.FilmsRepository
import com.example.filmstest.ui.theme.AppStrings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FilmsListUiState(
    val isLoading: Boolean = false,
    val films: List<Film> = emptyList(),
    val filteredFilms: List<Film> = emptyList(),
    val genres: List<String> = emptyList(),
    val selectedGenre: String? = null,
    val error: String? = null
)

class FilmsListViewModel(
    private val filmsRepository: FilmsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FilmsListUiState())
    val uiState: StateFlow<FilmsListUiState> = _uiState.asStateFlow()

    init {
        Log.d("FilmsListViewModel", "ViewModel initialized")
        Log.d("FilmsListViewModel", "Repository: $filmsRepository")
        loadFilms()
    }

    private fun loadFilms() {
        viewModelScope.launch {
            try {
                Log.d("FilmsListViewModel", "Starting to load films...")
                _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                
                filmsRepository.getFilms()
                    .onSuccess { films ->
                        try {
                            Log.d("FilmsListViewModel", "Films loaded successfully: ${films.size} films")
                            val sortedFilms = films.sortedBy { it.localized_name ?: "" }
                            val allGenres = films.flatMap { it.genres ?: emptyList() }.distinct().sorted()
                            
                            _uiState.value = _uiState.value.copy(
                                isLoading = false,
                                films = sortedFilms,
                                filteredFilms = sortedFilms,
                                genres = allGenres
                            )
                        } catch (e: Exception) {
                            Log.e("FilmsListViewModel", "Error processing films data", e)
                            _uiState.value = _uiState.value.copy(
                                isLoading = false,
                                error = AppStrings.DATA_PROCESSING_ERROR
                            )
                        }
                    }
                    .onFailure { exception ->
                        Log.e("FilmsListViewModel", "Failed to load films", exception)
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = exception.message ?: AppStrings.DATA_LOADING_ERROR
                        )
                    }
            } catch (e: Exception) {
                Log.e("FilmsListViewModel", "Unexpected error in loadFilms", e)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = AppStrings.UNEXPECTED_ERROR
                )
            }
        }
    }

    fun selectGenre(genre: String?) {
        try {
            val currentState = _uiState.value
            val newSelectedGenre = if (currentState.selectedGenre == genre) null else genre
            
            val filteredFilms = if (newSelectedGenre == null) {
                currentState.films
            } else {
                currentState.films.filter { it.genres?.contains(newSelectedGenre) == true }
            }
            
            _uiState.value = currentState.copy(
                selectedGenre = newSelectedGenre,
                filteredFilms = filteredFilms
            )
        } catch (e: Exception) {
            Log.e("FilmsListViewModel", "Error selecting genre", e)
        }
    }

    fun retry() {
        loadFilms()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
