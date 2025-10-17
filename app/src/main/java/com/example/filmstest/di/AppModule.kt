package com.example.filmstest.di

import com.example.filmstest.data.repository.FilmsRepository
import com.example.filmstest.data.network.networkModule
import com.example.filmstest.ui.viewmodel.FilmsListViewModel
import com.example.filmstest.ui.viewmodel.FilmDetailsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FilmsRepository(get()) }
}

val viewModelModule = module {
    viewModel { FilmsListViewModel(get()) }
    viewModel { FilmDetailsViewModel() }
}

val allModules = listOf(
    networkModule,
    appModule,
    viewModelModule
)
