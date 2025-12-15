package com.example.easytasks.data.repository

import com.example.easytasks.data.dao.TaskDao
import com.example.easytasks.data.models.Task
import kotlinx.coroutines.flow.Flow

class OfflineTaskRepository(private val taskDao: TaskDao) : TaskRepository {
    override suspend fun insertTask(task: Task) = taskDao.insert(task)

    override suspend fun updateTask(task: Task) = taskDao.update(task)

    override suspend fun deleteTask(task: Task) = taskDao.delete(task)

    override fun getAllTasksStream(): Flow<List<Task>> = taskDao.getAllTasks()

    override fun getAllTasksInProjectStream(projectId: Int): Flow<List<Task>> =
        taskDao.getAllTasksInProject(projectId)

    override fun getTaskStream(id: Int): Flow<Task?> = taskDao.getTask(id)
}