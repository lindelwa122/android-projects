package com.example.storm.useractivityrecog

import android.os.Build
import androidx.compose.runtime.Composable
import android.Manifest
import android.annotation.SuppressLint
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.storm.utils.CUSTOM_INTENT_USER_ACTION
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.storm.shared.PermissionBox
import com.google.android.gms.tasks.Task
import com.google.android.gms.tasks.Tasks.await
import kotlinx.coroutines.job
import kotlinx.coroutines.withContext

@SuppressLint("MissingPermission")
@Composable
fun UserActivityRecognitionScreen() {
    val activityPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        Manifest.permission.ACTIVITY_RECOGNITION
    } else {
        "com.google.android.gms.permission.ACTIVITY_RECOGNITION"
    }

    PermissionBox(permissions = listOf(activityPermission)
    ) {
        UserActivityRecognitionContent()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("inlinedApi")
@RequiresPermission(
    anyOf = [
        Manifest.permission.ACTIVITY_RECOGNITION,
        "com.google.android.gms.permission.ACTIVITY_RECOGNITION",
    ],
)
@Composable
fun UserActivityRecognitionContent() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val manager = remember {
        UserActivityTransitionManager(context)
    }
    var currentUserActivity by remember {
        mutableStateOf("")
    }

    // Calling deregister on dispose
    DisposableEffect(LocalLifecycleOwner.current) {
        onDispose {
            scope.launch(Dispatchers.IO) {
                manager.deregisterActivityTransitions()
            }
        }
    }

    // Register a local broadcast to receive activity transition updates
    UserActivityBroadcastReceiver(systemAction = CUSTOM_INTENT_USER_ACTION) { userActivity ->
        Log.d("EVENT HAPPENED", "Triggered!!!!")
        currentUserActivity = userActivity
    }

    var showRegisteredAlert by rememberSaveable { mutableStateOf(false) }
    var registeredMessage by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Spacer(
            modifier = Modifier.padding(24.dp)
        )

        Button(
            onClick = {
                scope.launch(Dispatchers.IO) {
                    val result = manager.registerActivityTransitions()
                    withContext(Dispatchers.Main) {
                        showRegisteredAlert = true
                        registeredMessage = if (result.isSuccess) {
                            "Registered successfully"
                        } else {
                            "Registering failed"
                        }
                    }
                }
                Log.d("LOOK", "It did get here!! Let's look again")
            }
        ) {
            Text(text = "Register for activity transition updates")
        }
        Button(
            onClick = {
                currentUserActivity = ""
                scope.launch(Dispatchers.IO) {
                    manager.deregisterActivityTransitions()
                }
            },
        ) {
            Text(text = "Deregister for activity transition updates")
        }
        if (currentUserActivity.isNotBlank()) {
            Text(
                text = "CurrentActivity is = $currentUserActivity",
            )
        }
        if (showRegisteredAlert) {
            BasicAlertDialog(
                onDismissRequest = { showRegisteredAlert = false },
                properties = DialogProperties(), content = {
                    Text(text = registeredMessage)
                })
        }
    }
}