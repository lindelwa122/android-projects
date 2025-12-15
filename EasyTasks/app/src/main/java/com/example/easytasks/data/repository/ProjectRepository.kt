package com.example.easytasks.data.repository

import com.example.easytasks.data.models.Project
import kotlinx.coroutines.flow.Flow

interface ProjectRepository {
    /**
     * Insert project in the data source
     */
    suspend fun insertProject(project: Project)

    /**
     * Update project in the data source
     */
    suspend fun updateProject(project: Project)

    /**
     * Delete project from the data source
     */
    suspend fun deleteProject(project: Project)

    /**
     * Retrieve all projects from the data source
     */
    fun getAllProjectsStream(): Flow<List<Project>>

    /**
     * Retrieve a project from the given data source that matches with the [id]
     */
    fun getProjectStream(id: Int): Flow<Project?>
}