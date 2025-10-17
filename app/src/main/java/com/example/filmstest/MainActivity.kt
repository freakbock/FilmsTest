package com.example.filmstest

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.filmstest.data.model.Film
import com.example.filmstest.di.allModules
import com.example.filmstest.ui.fragment.FilmsListFragment
import com.example.filmstest.ui.fragment.FilmDetailsFragment
import com.example.filmstest.utils.SafeExecutor
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        Log.d("MainActivity", "onCreate started")
        
        try {
            Log.d("MainActivity", "Starting Koin for the first time")
            startKoin {
                androidContext(this@MainActivity)
                modules(allModules)
            }
            Log.d("MainActivity", "Koin started with modules: ${allModules.size}")
        } catch (e: org.koin.core.error.KoinApplicationAlreadyStartedException) {
            Log.d("MainActivity", "Koin already initialized, skipping")
        }
        
        if (savedInstanceState == null) {
            Log.d("MainActivity", "Creating FilmsListFragment")
            supportFragmentManager.commit {
                replace(android.R.id.content, FilmsListFragment())
            }
        }
        
        Log.d("MainActivity", "onCreate completed")
    }
    
    fun navigateToFilmDetails(film: Film) {
        SafeExecutor.safeExecute("MainActivity") {
            supportFragmentManager.commit {
                replace(android.R.id.content, FilmDetailsFragment.newInstance(film))
                addToBackStack(null)
            }
        }
    }
}