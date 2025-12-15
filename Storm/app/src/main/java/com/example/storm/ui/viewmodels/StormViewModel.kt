package com.example.storm.ui.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.storm.StormApplication
import com.example.storm.data.repositories.WorkManagerStormRepository
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY

class StormViewModel (private val workManagerStormRepository: WorkManagerStormRepository) : ViewModel() {
    fun analyseRoad() {
        Log.d("ANALYSE ROAD", "Analysing the road")
        workManagerStormRepository.analyseRoad()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val workManagerStormRepository =
                    (this[APPLICATION_KEY] as StormApplication).container.workManagerStormRepository
                StormViewModel(
                    workManagerStormRepository = workManagerStormRepository
                )
            }
        }
    }
}