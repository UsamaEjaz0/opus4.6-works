package org.example.todoapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.example.todoapp.presentation.model.TodoEvent
import org.example.todoapp.presentation.model.TodoListUiState
import org.example.todoapp.ui.components.molecules.FilterBar
import org.example.todoapp.ui.components.molecules.StatsBar
import org.example.todoapp.ui.components.molecules.TodoInputField
import org.example.todoapp.ui.components.organisms.EmptyState
import org.example.todoapp.ui.components.organisms.ErrorSnackbar
import org.example.todoapp.ui.components.organisms.TodoList
import org.example.todoapp.ui.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(
    uiState: TodoListUiState,
    onEvent: (TodoEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Todo",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = Spacing.large)
            ) {
                Spacer(modifier = Modifier.height(Spacing.large))

                TodoInputField(
                    value = uiState.inputText,
                    onValueChange = { onEvent(TodoEvent.InputChanged(it)) },
                    onSubmit = { onEvent(TodoEvent.AddTodo) },
                    isSubmitEnabled = uiState.isInputValid
                )

                Spacer(modifier = Modifier.height(Spacing.medium))

                FilterBar(
                    currentFilter = uiState.filter,
                    onFilterChange = { onEvent(TodoEvent.FilterChanged(it)) }
                )

                if (uiState.stats.total > 0) {
                    Spacer(modifier = Modifier.height(Spacing.small))

                    StatsBar(
                        stats = uiState.stats,
                        onClearCompleted = { onEvent(TodoEvent.ClearCompleted) }
                    )
                }

                Spacer(modifier = Modifier.height(Spacing.medium))

                if (uiState.isEmpty) {
                    EmptyState(
                        filter = uiState.filter,
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    TodoList(
                        todos = uiState.todos,
                        onToggleComplete = { id -> onEvent(TodoEvent.ToggleTodo(id)) },
                        onDelete = { id -> onEvent(TodoEvent.DeleteTodo(id)) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            ErrorSnackbar(
                error = uiState.error,
                onDismiss = { onEvent(TodoEvent.DismissError) },
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
            )
        }
    }
}
