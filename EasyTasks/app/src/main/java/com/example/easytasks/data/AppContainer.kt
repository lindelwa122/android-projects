package com.example.easytasks.data

import android.content.Context
import com.example.easytasks.data.database.EasyTasksDatabase
import com.example.easytasks.data.repository.OfflineProjectRepository
import com.example.easytasks.data.repository.OfflineTaskRepository
import com.example.easytasks.data.repository.OfflineUserRepository
import com.example.easytasks.data.repository.ProjectRepository
import com.example.easytasks.data.repository.TaskRepository
import com.example.easytasks.data.repository.UserRepository

/**
 * App container for Dependency injection
 */
interface AppContainer {
    val userRepository: UserRepository
    val projectRepository: ProjectRepository
    val taskRepository: TaskRepository
}

/**
 * [AppContainer] implementation that provides instance of offline repositories
 */
class AppDataContainer(private val context: Context) : AppContainer {
    /**
     * Implementation for [UserRepository]
     */
    override val userRepository: UserRepository by lazy {
        OfflineUserRepository(EasyTasksDatabase.getDatabase(context).userDao())
    }

    /**
     * Implementation for [ProjectRepository]
     */
    override val projectRepository: ProjectRepository by lazy {
        OfflineProjectRepository(EasyTasksDatabase.getDatabase(context).projectDao())
    }

    /**
     * Implementation for [TaskRepository]
     */
    override val taskRepository: TaskRepository by lazy {
        OfflineTaskRepository(EasyTasksDatabase.getDatabase(context).taskDao())
    }
}