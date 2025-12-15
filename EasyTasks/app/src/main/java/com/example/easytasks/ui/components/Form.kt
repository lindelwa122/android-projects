package com.example.easytasks.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.easytasks.ui.theme.EasyTasksTheme

@Composable
fun Form(
    title: String,
    submitText: String,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    fields: (@Composable () -> Unit)
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        fields.invoke()

        Button(
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth(),
            enabled = true,
        ) {
            Text(text = submitText)
        }
    }
}

@Preview
@Composable
fun FormPreview() {
    val inputFieldModifier: Modifier = Modifier
        .fillMaxWidth()
        .padding(bottom = 12.dp)

    EasyTasksTheme {
        Form(
            title = "Login",
            submitText = "Submit",
            onSubmit = {}
        ) {
            InputField(
                label = "Username",
                value = "",
                onValueChange = {},
                modifier = inputFieldModifier
            )

            InputField(
                label = "Password",
                value = "",
                onValueChange = {},
                modifier = inputFieldModifier
            )
        }
    }
}
