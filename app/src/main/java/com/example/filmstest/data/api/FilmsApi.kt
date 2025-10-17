package com.example.filmstest.data.api

import com.example.filmstest.data.model.FilmsResponse
import retrofit2.http.GET

interface FilmsApi {
    @GET("films.json")
    suspend fun getFilms(): FilmsResponse
}
