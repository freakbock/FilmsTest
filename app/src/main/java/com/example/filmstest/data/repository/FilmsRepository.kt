package com.example.filmstest.data.repository

import android.util.Log
import com.example.filmstest.data.api.FilmsApi
import com.example.filmstest.data.model.Film
import com.example.filmstest.ui.theme.AppStrings
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLHandshakeException

class FilmsRepository(
    private val filmsApi: FilmsApi
) {
    suspend fun getFilms(): Result<List<Film>> {
        return try {
            val startTime = System.currentTimeMillis()
            Log.d("FilmsRepository", "Starting API request at ${startTime}...")
            
            val response = filmsApi.getFilms()
            
            val endTime = System.currentTimeMillis()
            val duration = endTime - startTime
            Log.d("FilmsRepository", "API response received: ${response.films.size} films in ${duration}ms")
            
            Result.success(response.films)
        } catch (e: Exception) {
            Log.e("FilmsRepository", "API request failed", e)
            
            val userFriendlyMessage = when (e) {
                is SocketTimeoutException -> AppStrings.NETWORK_ERROR
                is ConnectException -> AppStrings.NETWORK_ERROR
                is UnknownHostException -> AppStrings.NETWORK_ERROR
                is SSLHandshakeException -> AppStrings.NETWORK_ERROR
                else -> if (e.message?.contains("timeout") == true) AppStrings.NETWORK_ERROR else AppStrings.DATA_LOADING_ERROR
            }
            
            Result.failure(Exception(userFriendlyMessage))
        }
    }
}
