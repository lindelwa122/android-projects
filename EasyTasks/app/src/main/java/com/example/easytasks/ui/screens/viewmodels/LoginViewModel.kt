package com.example.easytasks.ui.screens.viewmodels

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.easytasks.data.models.User
import com.example.easytasks.data.repository.UserRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate

class LoginViewModel(private val userRepository: UserRepository) : ViewModel() {
    /**
     * Holds current user ui state
     */
    var uiState by mutableStateOf(UserUiState())
        private set

    /**
     * Updates the [uiState] with thew value provided in the argument. This method also triggers
     * a validation for input values.
     */
    fun updateUiState(userDetails: UserDetails) {
        uiState =
            UserUiState(userDetails = userDetails, isEntryValid = validateInput(
                ui = userDetails
            ))
    }

    /**
     * Update the [User]'s session in the data source
     * if the user's password matches.
     */
    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun login(): Boolean {
        if (validateInput()) {
            // Get user
            val user: StateFlow<UserDetails> = userRepository.getUserStream()
                .filterNotNull()
                .map { UserDetails(id = it.id, username = it.username, password = it.password) }
                .stateIn(
                    scope = viewModelScope,
                    started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                    initialValue = UserDetails()
                )

            if (uiState.userDetails.password != user.value.password) {
                return true
            }

            val now: LocalDate = LocalDate.now()
            val fiveDaysTime: LocalDate = now.plusDays(5)

            // Update user's session
            userRepository.updateUser(
                uiState.userDetails.toUser(fiveDaysTime.toEpochDay())
            )

            return true
        }
        return false
    }

    private fun validateInput(ui: UserDetails = uiState.userDetails): Boolean {
        return with(ui) {
            username.isNotBlank() && password.isNotBlank()
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}