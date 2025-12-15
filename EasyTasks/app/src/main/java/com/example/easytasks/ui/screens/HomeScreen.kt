package com.example.easytasks.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.easytasks.ui.navigation.NavigationDestination
import com.example.easytasks.ui.theme.EasyTasksTheme
import com.example.easytasks.R

object HomeDestination : NavigationDestination {
    override val route = "home"
    override val titleRes = R.string.app_name
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Home",
        fontSize = 40.sp
    )
}

@Preview
@Composable
fun HomeScreenPreview() {
    EasyTasksTheme {
        HomeScreen()
    }
}