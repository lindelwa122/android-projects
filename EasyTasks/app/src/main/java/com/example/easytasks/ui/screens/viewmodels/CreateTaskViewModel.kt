package com.example.easytasks.ui.screens.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.easytasks.data.models.Priority
import com.example.easytasks.data.models.Task
import com.example.easytasks.data.repository.TaskRepository
import java.util.Date

/**
 * ViewModel to validate and insert items in the Room database
 */
class CreateTaskViewModel(private val taskRepository: TaskRepository) : ViewModel() {
    /**
     * Holds current task ui state
     */
    var taskUiState by mutableStateOf(TaskUiState())
        private set

    /**
     * Updates the [taskUiState] with the value provided in the argument. This method also triggers
     * a validation for input values
     */
    fun updateUiState(taskDetails: TaskDetails) {
        taskUiState =
            TaskUiState(taskDetails = taskDetails, isEntryValid = validateInput(taskDetails))
    }

    /**
     * Inserts a [Task] in the Room database
     */
    suspend fun saveItem() {
        if (validateInput()) {
            taskRepository.insertTask(taskUiState.taskDetails.toTask())
        }
    }

    private fun validateInput(uiState: TaskDetails = taskUiState.taskDetails): Boolean {
        return with(uiState) {
            title.isNotBlank() &&
                    priority.isNotBlank() &&
                    dueDate.isNotBlank() &&
                    projectId.isNotBlank()
        }
    }
}

/**
 * Represents Ui State for a Task.
 */
data class TaskUiState(
    val taskDetails: TaskDetails = TaskDetails(),
    val isEntryValid: Boolean = false
)

data class TaskDetails(
    val id: Int = 0,
    val title: String = "",
    val priority: String = "",
    val dueDate: String = "",
    val projectId: String = "",
)

fun TaskDetails.toTask(): Task = Task(
    id = id,
    title = title,
    priority = Priority.valueOf(priority),
    dueDate = dueDate.toIntOrNull() ?: 0,
    projectId = projectId.toIntOrNull() ?: 0
)

fun Task.formattedDueDate(): Date {
    return Date(dueDate.toLong())
}

/**
 * Extension function to convert [Task] to [TaskUiState]
 */
fun Task.toTaskUiState(isEntryValid: Boolean = false): TaskUiState = TaskUiState(
    taskDetails = this.toTaskDetails(),
    isEntryValid = isEntryValid
)

/**
 * Extension function to convert [Task] to [TaskDetails]
 */
fun Task.toTaskDetails(): TaskDetails = TaskDetails(
    id = id,
    title = title,
    priority = priority.toString(),
    dueDate = dueDate.toString(),
    projectId = projectId.toString()
)