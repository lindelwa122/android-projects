package com.example.easytasks.ui.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.easytasks.ui.components.Form
import com.example.easytasks.ui.navigation.NavigationDestination
import com.example.easytasks.ui.theme.EasyTasksTheme
import com.example.easytasks.R
import com.example.easytasks.ui.screens.viewmodels.LoginViewModel
import com.example.easytasks.ui.screens.viewmodels.UserDetails
import com.example.easytasks.ui.screens.viewmodels.UserUiState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.easytasks.ui.AppViewModelProvider
import kotlinx.coroutines.launch

object LoginDestination : NavigationDestination {
    override val route = "login"
    override val titleRes = R.string.login_title
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun LoginScreen(
    navigateToHome: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    Scaffold { innerPadding ->
        LoginBody(
            userUiState = viewModel.uiState,
            userDetails = viewModel.uiState.userDetails,
            onUserValueChange = viewModel::updateUiState,
            onSubmitClick = {
                coroutineScope.launch {
                    viewModel.login()
                    navigateToHome()
                }
            },
            modifier = Modifier
                .padding(
                    start = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
                    top = innerPadding.calculateTopPadding(),
                    end = innerPadding.calculateLeftPadding(LocalLayoutDirection.current)
                )
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

@Composable
fun LoginBody(
    userUiState: UserUiState,
    userDetails: UserDetails,
    onUserValueChange: (UserDetails) -> Unit,
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val inputFieldModifier: Modifier = Modifier
        .fillMaxWidth()
        .padding(bottom = 12.dp)

    Form(
        title = "Login",
        submitText = "Submit",
        onSubmit = onSubmitClick,
        modifier = modifier
    ) {
        TextField(
            label = { Text(text = "username") },
            value = userUiState.userDetails.username,
            onValueChange = { onUserValueChange(userDetails.copy(username = it)) },
            modifier = inputFieldModifier,
        )

        TextField(
            label = { Text(text = "password") },
            value = userUiState.userDetails.password,
            onValueChange = { onUserValueChange(userDetails.copy(password = it)) },
            modifier = inputFieldModifier,
        )
    }
}

@Preview
@Composable
fun LoginBodyPreview() {
    val viewModel: LoginViewModel = viewModel(factory = AppViewModelProvider.Factory)

    EasyTasksTheme {
        LoginBody(
            userUiState = viewModel.uiState,
            onUserValueChange = viewModel::updateUiState,
            onSubmitClick = {},
            userDetails = viewModel.uiState.userDetails,
            modifier = Modifier.fillMaxHeight()
                .padding(16.dp)
        )
    }
}