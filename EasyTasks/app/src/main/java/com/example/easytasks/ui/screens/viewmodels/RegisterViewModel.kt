package com.example.easytasks.ui.screens.viewmodels

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.easytasks.data.models.User
import com.example.easytasks.data.repository.UserRepository
import java.time.LocalDate
import java.util.Date

class RegisterViewModel(private val userRepository: UserRepository) : ViewModel() {
    /**
     * Holds current user ui state
     */
    var userUiState by mutableStateOf(UserUiState())
        private set

    /**
     * Updates the [userUiState] with the value provided in the argument. This method also triggers
     * a validation for input values.
     */
    fun updateUiState(userDetails: UserDetails) {
        userUiState =
            UserUiState(userDetails = userDetails, isEntryValid = validateInput(userDetails))
    }

    /**
     * Inserts [User] in the Room database
     */
    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun saveUser() {
        if (validateInput()) {
            val now: LocalDate = LocalDate.now()
            userRepository.insertUser(userUiState.userDetails.toUser(
                sessionExpiryDateInMill = now.plusDays(5).toEpochDay()
            ))
        }
    }

    private fun validateInput(uiState: UserDetails = userUiState.userDetails): Boolean {
        return with(uiState) {
            username.isNotBlank() && password.isNotBlank() && password == confirmPassword
        }
    }
}

/**
 * Represents Ui State for an Item
 */
data class UserUiState(
    val userDetails: UserDetails = UserDetails(),
    val isEntryValid: Boolean = false
)

data class UserDetails(
    val id: Int = 0,
    val username: String = "",
    val password: String = "",
    val confirmPassword: String = ""
)

fun UserDetails.toUser(sessionExpiryDateInMill: Long): User = User(
    id = id,
    username = username,
    sessionExpiryDateInMill = sessionExpiryDateInMill.toInt(),
    password = password
)

fun User.hasSessionExpired(): Boolean {
    val sessionExpiryDate = Date(sessionExpiryDateInMill.toLong())
    val now = Date()
    return now.after(sessionExpiryDate)
}

/**
 * Extension function to convert [User] to [UserUiState]
 */
fun User.toUserUiState(isEntryValid: Boolean = false): UserUiState = UserUiState(
    userDetails = this.toUserDetails(),
    isEntryValid = isEntryValid
)

/**
 * Extension function to convert [User] to [UserDetails]
 */
fun User.toUserDetails(): UserDetails = UserDetails(
    id = id,
    username = username,
    password = password
)