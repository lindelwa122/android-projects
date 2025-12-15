package com.example.easytasks.ui.screens

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.easytasks.ui.components.Form
import com.example.easytasks.ui.components.InputField
import com.example.easytasks.ui.navigation.NavigationDestination
import com.example.easytasks.ui.theme.EasyTasksTheme
import com.example.easytasks.R
import com.example.easytasks.data.models.Priority
import com.example.easytasks.ui.screens.viewmodels.ProjectDetails
import com.example.easytasks.ui.screens.viewmodels.ProjectUiState
import com.example.easytasks.ui.screens.viewmodels.UserUiState
import kotlinx.coroutines.flow.MutableStateFlow

object CreateProjectDestination : NavigationDestination {
    override val route = "create_project"
    override val titleRes = R.string.create_project_title
    const val projectIdArg = "projectId"
    val routeWithArgs = "$route/{$projectIdArg}"
}

@Composable
fun CreateProjectBody(
    projectUiState: ProjectUiState,
    projectDetails: ProjectDetails,
    onProjectValueChange: (ProjectDetails) -> Unit,
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val inputFieldModifier: Modifier = Modifier
        .fillMaxWidth()
        .padding(bottom = 12.dp)

    var dropdownExpand by rememberSaveable { mutableStateOf(false) }

    Form(
        title = "Create a Project",
        submitText = "Create Project",
        onSubmit = {},
        modifier = modifier
    ) {
        TextField(
            label = { Text(text = "Title") },
            value = projectUiState.projectDetails.title,
            onValueChange = { onProjectValueChange(projectDetails.copy(title = it)) },
            modifier = inputFieldModifier
        )

        TextField(
            label = { Text(text = "Choose Priority") },
            value = "",
            onValueChange = { dropdownExpand = !dropdownExpand },
            modifier = inputFieldModifier
        )

        DropdownMenu(
            expanded = dropdownExpand,
            onDismissRequest = { dropdownExpand = !dropdownExpand }
        ) {
            DropdownMenuItem(
                text = { Text("High Priority") },
                onClick = { onProjectValueChange(
                    projectDetails.copy(priority = Priority.HIGH_PRIORITY.toString())
                )}
            )
            DropdownMenuItem(
                text = { Text(text = "Medium Priority") },
                onClick = { onProjectValueChange(
                    projectDetails.copy(priority = Priority.MEDIUM_PRIORITY.toString())
                )}
            )
            DropdownMenuItem(
                text = { Text("Low Priority")},
                onClick = {}
            )
        }

        InputField(
            label = "Description",
            value = "",
            onValueChange = {},
            modifier = inputFieldModifier
        )
    }
}

@Preview
@Composable
fun CreateProjectBodyPreview() {
    EasyTasksTheme {
        //CreateProjectBody(
          //  modifier = Modifier.fillMaxHeight()
            //    .padding(16.dp)
        //)
    }
}