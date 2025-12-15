package com.example.storm.useractivityrecog

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresPermission
import com.example.storm.utils.ActivityType
import com.example.storm.utils.CUSTOM_INTENT_USER_ACTION
import com.example.storm.utils.CUSTOM_REQUEST_CODE_USER_ACTION
import com.example.storm.utils.TransitionType
import com.google.android.gms.location.ActivityRecognition
import com.google.android.gms.location.ActivityTransition
import com.google.android.gms.location.ActivityTransitionRequest
import com.google.android.gms.location.ActivityTransitionResult
import com.google.android.gms.location.DetectedActivity
import java.util.jar.Manifest
import kotlinx.coroutines.tasks.await

class UserActivityTransitionManager(context: Context) {
    companion object {
        fun getActivityType(int: Int): ActivityType {
            return when(int) {
                0 -> ActivityType.IN_VEHICLE
                1 -> ActivityType.ON_BICYCLE
                2 -> ActivityType.ON_FOOT
                3 -> ActivityType.STILL
                4 -> ActivityType.UNKNOWN
                5 -> ActivityType.TILTING
                7 -> ActivityType.WALKING
                8 -> ActivityType.RUNNING
                else -> ActivityType.UNKNOWN
            }
        }

        fun getTransitionType(int: Int): TransitionType {
            return when (int) {
                0 -> TransitionType.STARTED
                1 -> TransitionType.STOPPED
                else -> TransitionType.NOTHING
            }
        }
    }

    private val activityTransitions: List<ActivityTransition> by lazy {
        listOf(
            getUserActivity(
                detectedActivity = DetectedActivity.IN_VEHICLE,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_ENTER
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.IN_VEHICLE,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_EXIT
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.ON_BICYCLE,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_ENTER
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.ON_BICYCLE,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_EXIT
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.WALKING,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_ENTER
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.WALKING,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_EXIT
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.RUNNING,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_ENTER
            ),
            getUserActivity(
                detectedActivity = DetectedActivity.RUNNING,
                transitionType = ActivityTransition.ACTIVITY_TRANSITION_EXIT
            )
        )
    }

    private val activityClient = ActivityRecognition.getClient(context)

    private val pendingIntent by lazy {
        PendingIntent.getBroadcast(
            context,
            CUSTOM_REQUEST_CODE_USER_ACTION,
            Intent(CUSTOM_INTENT_USER_ACTION),
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                PendingIntent.FLAG_CANCEL_CURRENT
            } else {
                PendingIntent.FLAG_MUTABLE
            }
        )
    }

    private fun getUserActivity(detectedActivity: Int, transitionType: Int): ActivityTransition {
        return ActivityTransition.Builder().setActivityType(detectedActivity)
            .setActivityTransition(transitionType).build()
    }

    @SuppressLint("InlinedApi")
    @RequiresPermission(
        anyOf = [
            android.Manifest.permission.ACTIVITY_RECOGNITION,
            "com.google.android.gms.permission.ACTIVITY_RECOGNITION"
        ]
    )
    suspend fun registerActivityTransitions() = kotlin.runCatching {
        activityClient.requestActivityTransitionUpdates(
            ActivityTransitionRequest(
                activityTransitions
            ), pendingIntent
        ).await()
    }

    @RequiresPermission(
        anyOf = [
            android.Manifest.permission.ACTIVITY_RECOGNITION,
            "com.google.android.gms.permissions.ACTIVITY_RECOGNITION"
        ]
    )
    suspend fun deregisterActivityTransitions() = kotlin.runCatching {
        activityClient.removeActivityUpdates(pendingIntent).await()
    }
}

