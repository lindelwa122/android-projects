package com.example.easytasks.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.easytasks.ui.screens.viewmodels.LoginViewModel
import com.example.easytasks.EasyTasksApplication
import com.example.easytasks.ui.screens.viewmodels.CreateProjectViewModel
import com.example.easytasks.ui.screens.viewmodels.CreateTaskViewModel
import com.example.easytasks.ui.screens.viewmodels.RegisterViewModel

/**
 * Provides Factory to create instance of ViewModel for the entire EasyTasks app
 */
object AppViewModelProvider {
    val Factory = viewModelFactory { 
        // Initializer for LoginViewModel
        initializer {
            LoginViewModel(
                easyTasksApplication().container.userRepository
            )
        }

        // Initializer for RegisterViewModel
        initializer {
            RegisterViewModel(
                easyTasksApplication().container.userRepository
            )
        }

        // Initializer for CreateTaskViewModel
        initializer {
            CreateTaskViewModel(
                easyTasksApplication().container.taskRepository
            )
        }

        // Initializer for CreateProjectViewModel
        initializer {
            CreateProjectViewModel(
                this.createSavedStateHandle(),
                easyTasksApplication().container.projectRepository
            )
        }
    }
}

/** Extension function to queries for [android.app.Application] object and returns an instance of
 * [EasyTasksApplication]
 */
fun CreationExtras.easyTasksApplication(): EasyTasksApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as EasyTasksApplication)