package com.example.storm.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.storm.StormApplication
import com.example.storm.ui.viewmodels.HomeViewModel

/**
 * Provides Factory to create instance of ViewModel for the entire Storm app
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                stormApplication().container.weatherRepository
            )
        }
    }
}

fun CreationExtras.stormApplication(): StormApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as StormApplication)