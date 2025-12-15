package com.example.storm.data.repositories

import android.content.Context
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.example.storm.workers.LocationWorker
import com.example.storm.workers.RouteAnalysisWorker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class WorkManagerStormRepository(context: Context) : StormRepository {
    private val workManager = WorkManager.getInstance(context)

    override val outputWorkInfo: Flow<WorkInfo?> = MutableStateFlow(null)

    override fun analyseRoad() {
        // Add work to get user location
        var continuation = workManager.beginWith(
            OneTimeWorkRequest.from(LocationWorker::class.java)
        )

        // Create WorkRequest to analyse the routes the user will take
        val routeAnalysisBuilder = OneTimeWorkRequestBuilder<RouteAnalysisWorker>()

        continuation = continuation.then(routeAnalysisBuilder.build())

        // Start the work
        continuation.enqueue()
    }

    override fun cancelWork() {}
}