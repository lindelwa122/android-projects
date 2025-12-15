package com.example.easytasks.ui.components

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.easytasks.ui.theme.EasyTasksTheme

@Composable
fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit?,
    modifier: Modifier = Modifier) {
    TextField(
        label = { Text(text = label) },
        value = value,
        onValueChange = { onValueChange },
        modifier = modifier,
    )
}

@Preview
@Composable
fun InputFieldPreview() {
    EasyTasksTheme {
        InputField(
            label = "Username",
            value = "",
            onValueChange = {},
            modifier = Modifier,
        )
    }
}
