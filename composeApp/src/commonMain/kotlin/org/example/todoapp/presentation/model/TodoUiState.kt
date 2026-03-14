package org.example.todoapp.presentation.model

import androidx.compose.runtime.Immutable
import org.example.todoapp.domain.model.Priority
import org.example.todoapp.domain.model.SortOrder
import org.example.todoapp.domain.model.Todo
import org.example.todoapp.domain.model.TodoFilter
import org.example.todoapp.domain.model.TodoId

@Immutable
data class TodoListUiState(
    val todos: List<TodoItemUiState> = emptyList(),
    val filter: TodoFilter = TodoFilter.All,
    val sortOrder: SortOrder = SortOrder.CREATED_DESC,
    val inputText: String = "",
    val isLoading: Boolean = false,
    val error: ErrorState? = null,
    val stats: TodoStats = TodoStats()
) {
    val isEmpty: Boolean get() = todos.isEmpty()
    val hasCompletedTodos: Boolean get() = stats.completed > 0
    val isInputValid: Boolean get() = inputText.isNotBlank()
}

@Immutable
data class TodoItemUiState(
    val id: TodoId,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val priority: Priority,
    val priorityLabel: String,
    val createdAtFormatted: String,
    val isDeleting: Boolean = false
)

@Immutable
data class TodoStats(
    val total: Int = 0,
    val completed: Int = 0,
    val active: Int = 0
) {
    val completionPercentage: Float
        get() = if (total == 0) 0f else completed.toFloat() / total
}

@Immutable
sealed interface ErrorState {
    val message: String

    data class AddFailed(override val message: String) : ErrorState
    data class DeleteFailed(override val message: String) : ErrorState
    data class UpdateFailed(override val message: String) : ErrorState
    data class LoadFailed(override val message: String) : ErrorState
}

fun Todo.toUiState(isDeleting: Boolean = false): TodoItemUiState = TodoItemUiState(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    priority = priority,
    priorityLabel = when (priority) {
        Priority.LOW -> "Low"
        Priority.NORMAL -> "Normal"
        Priority.HIGH -> "High"
        Priority.URGENT -> "Urgent"
    },
    createdAtFormatted = formatTimestamp(createdAt),
    isDeleting = isDeleting
)

private fun formatTimestamp(timestamp: Long): String {
    val seconds = timestamp / 1000
    val minutes = seconds / 60
    val hours = minutes / 60
    val days = hours / 24

    return when {
        days > 0 -> "${days}d ago"
        hours > 0 -> "${hours}h ago"
        minutes > 0 -> "${minutes}m ago"
        else -> "Just now"
    }
}
