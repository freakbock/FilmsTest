package com.example.filmstest.utils

import com.example.filmstest.data.model.Film
import com.example.filmstest.ui.theme.AppStrings
import java.util.Locale

object DataFormatter {
    
    fun formatFilmTitle(film: Film): String {
        return film.localized_name ?: AppStrings.NO_TITLE
    }
    
    fun formatFilmGenresAndYear(film: Film): String {
        val genres = film.genres?.joinToString(", ") ?: AppStrings.UNKNOWN
        return "$genres, ${film.year}${AppStrings.YEAR_SUFFIX}"
    }
    
    fun formatFilmDescription(film: Film): String {
        return film.description ?: AppStrings.DESCRIPTION_UNAVAILABLE
    }
    
    fun formatRating(rating: Double): String {
        return String.format(Locale.US, "%.1f", rating)
    }
    
    fun capitalizeFirstLetter(text: String): String {
        return text.replaceFirstChar { it.uppercase() }
    }
}
