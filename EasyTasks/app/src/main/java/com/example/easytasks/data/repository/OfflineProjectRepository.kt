package com.example.easytasks.data.repository

import com.example.easytasks.data.dao.ProjectDao
import com.example.easytasks.data.models.Project
import kotlinx.coroutines.flow.Flow

class OfflineProjectRepository(private val projectDao: ProjectDao) : ProjectRepository {
    override suspend fun insertProject(project: Project) = projectDao.insert(project)

    override suspend fun updateProject(project: Project) = projectDao.update(project)

    override suspend fun deleteProject(project: Project) = projectDao.delete(project)

    override fun getAllProjectsStream(): Flow<List<Project>> = projectDao.getAllProjects()

    override fun getProjectStream(id: Int): Flow<Project?> = projectDao.getProject(id)
}