package com.example.easytasks.data.repository

import com.example.easytasks.data.models.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    /**
     * Insert task in the data source
     */
    suspend fun insertTask(task: Task)

    /**
     * Update task in the data source
     */
    suspend fun updateTask(task: Task)

    /**
     * Delete task from the data source
     */
    suspend fun deleteTask(task: Task)

    /**
     * Retrieve all tasks from the given data source
     */
    fun getAllTasksStream(): Flow<List<Task>>

    /**
     * Retrieve all tasks from the given data source that matches with the [projectId]
     */
    fun getAllTasksInProjectStream(projectId: Int): Flow<List<Task>>

    /**
     * Retrieve a task from the given data source that matches with the [id]
     */
    fun getTaskStream(id: Int): Flow<Task?>
}