package com.example.easytasks.ui.screens.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.easytasks.data.models.Priority
import com.example.easytasks.data.models.Project
import com.example.easytasks.data.repository.ProjectRepository
import com.example.easytasks.ui.screens.CreateProjectDestination

/**
 * ViewModel to retrieve, update and delete an item from the [ProjectRepository]'s data source
 */
class CreateProjectViewModel(
    savedStateHandle: SavedStateHandle,
    private val projectRepository: ProjectRepository,
) : ViewModel() {
    private val projectId: Int = checkNotNull(savedStateHandle[CreateProjectDestination.projectIdArg])

    /**
     * Holds current project ui state
     */
    var projectUiState by mutableStateOf(ProjectUiState())
        private set

    /**
     * Updates the [projectUiState] with the value provided in the argument. This method also
     * triggers a validation for input values.
     */
    fun updateUiState(projectDetails: ProjectDetails) {
        projectUiState =
            ProjectUiState(projectDetails = projectDetails, isEntryValid =
                validateInput(projectDetails))
    }

    /**
     * Creates the item in the [ProjectRepository]'s data source
     */
    suspend fun saveProject() {
        if (validateInput()) {
            projectRepository.insertProject(projectUiState.projectDetails.toProject())
        }
    }

    private fun validateInput(uiState: ProjectDetails = projectUiState.projectDetails): Boolean {
        return with(uiState) {
            priority.isNotBlank() && description.isNotBlank()
        }
    }
}

/**
 * Represents Ui State for a project
 */
data class ProjectUiState(
    val projectDetails: ProjectDetails = ProjectDetails(),
    val isEntryValid: Boolean = false
)

data class ProjectDetails(
    val id: Int = 0,
    val title: String = "",
    val priority: String = "",
    val description: String = "",
)

fun ProjectDetails.toProject(): Project = Project(
    id = id,
    title = title,
    priority = Priority.valueOf(priority),
    description = description
)

/**
 * Extension function to convert [Project] to [ProjectUiState]
 */
fun Project.toProjectUiState(isEntryValid: Boolean = false): ProjectUiState = ProjectUiState(
    projectDetails = this.toProjectDetails(),
    isEntryValid = isEntryValid
)

/**
 * Extension function to convert [Project] to [ProjectDetails]
 */
fun Project.toProjectDetails(): ProjectDetails = ProjectDetails(
    id = id,
    title = title,
    priority = priority.toString(),
    description = description
)