package com.example.storm.data.repositories

import androidx.work.WorkInfo
import kotlinx.coroutines.flow.Flow

interface StormRepository {
    val outputWorkInfo: Flow<WorkInfo?>
    fun analyseRoad()
    fun cancelWork()
}