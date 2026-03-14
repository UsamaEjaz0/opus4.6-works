package org.example.todoapp.domain.model

sealed interface TodoFilter {
    data object All : TodoFilter
    data object Active : TodoFilter
    data object Completed : TodoFilter

    fun apply(todos: List<Todo>): List<Todo> = when (this) {
        All -> todos
        Active -> todos.filter { !it.isCompleted }
        Completed -> todos.filter { it.isCompleted }
    }
}

enum class SortOrder {
    CREATED_DESC,
    CREATED_ASC,
    PRIORITY_DESC,
    PRIORITY_ASC,
    ALPHABETICAL
}

fun List<Todo>.sorted(order: SortOrder): List<Todo> = when (order) {
    SortOrder.CREATED_DESC -> sortedByDescending { it.createdAt }
    SortOrder.CREATED_ASC -> sortedBy { it.createdAt }
    SortOrder.PRIORITY_DESC -> sortedByDescending { it.priority.weight }
    SortOrder.PRIORITY_ASC -> sortedBy { it.priority.weight }
    SortOrder.ALPHABETICAL -> sortedBy { it.title.lowercase() }
}
