package com.example.easytasks.ui.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.easytasks.ui.components.Form
import com.example.easytasks.ui.components.InputField
import com.example.easytasks.ui.theme.EasyTasksTheme
import java.time.Instant
import java.util.Calendar

@Composable
fun CreateTask(modifier: Modifier = Modifier) {
    Form(
        title = "Create a Task",
        submitText = "Create Task",
        onSubmit = {},
        modifier = modifier
    ) {
        InputField(
            label = "Title",
            value = "",
            onValueChange = {}
        )

        InputField(
            label = "Priority",
            value = "",
            onValueChange = {}
        )

        DropdownMenu(
            expanded = false,
            onDismissRequest = {},
        ) {
            DropdownMenuItem(
                text = { Text(text = "High Priority") },
                onClick = {},
            )

            DropdownMenuItem(
                text = { Text(text = "Medium Priority") },
                onClick = {},
            )

            DropdownMenuItem(
                text = { Text(text = "Low Priority") },
                onClick = {},
            )
        }

        Button(onClick = {}) {
            Text(text = "Pick Due Date (Date)")
        }

        Button(onClick = {}) {
            Text(text = "Pick Due Date (Time)")
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun CreateTaskPreview() {
    var showDialog by rememberSaveable { mutableStateOf(true) }

    EasyTasksTheme {
        PickDateDialog (
            onConfirm = { showDialog = !showDialog },
            onDismiss = { showDialog = !showDialog},
            showDialog
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickTimeDialog(
    onConfirm: (TimePickerState) -> Unit,
    onDismiss: () -> Unit,
    showDialog: Boolean
) {
    val currentTime = Calendar.getInstance()

    val timePickerState = rememberTimePickerState(
        initialHour = currentTime.get(Calendar.HOUR_OF_DAY),
        initialMinute = currentTime.get(Calendar.MINUTE),
        is24Hour = true,
    )

    TimePickerDialog(
        showDialog = showDialog,
        onDismiss = { onDismiss() },
        onConfirm = { onConfirm(timePickerState) }
    ) {
        TimePicker(
            state = timePickerState,
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickDateDialog(
    onConfirm: (DatePickerState) -> Unit,
    onDismiss: () -> Unit,
    showDialog: Boolean
) {
    val now: Instant = Instant.now()

    val dateTimePicker = rememberDatePickerState(
        initialSelectedDateMillis = now.toEpochMilli(),
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                return utcTimeMillis > now.toEpochMilli()
            }
        }
    )

    TimePickerDialog(
        showDialog = showDialog,
        onDismiss = { onDismiss() },
        onConfirm = { onConfirm(dateTimePicker) }
    ) {
        DatePicker(
            state = dateTimePicker
        )
    }
}

@Composable
fun TimePickerDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    showDialog: Boolean,
    content: @Composable () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            dismissButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("Dismiss")
                }
            },
            confirmButton = {
                TextButton(onClick = { onConfirm() }) {
                    Text("OK")
                }
            },
            text = { content() }
        )
    }
}