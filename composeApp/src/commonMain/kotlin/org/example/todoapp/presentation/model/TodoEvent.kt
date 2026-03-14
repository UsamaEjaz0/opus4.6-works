package org.example.todoapp.presentation.model

import org.example.todoapp.domain.model.Priority
import org.example.todoapp.domain.model.SortOrder
import org.example.todoapp.domain.model.TodoFilter
import org.example.todoapp.domain.model.TodoId

sealed interface TodoEvent {
    data class InputChanged(val text: String) : TodoEvent
    data object AddTodo : TodoEvent
    data class ToggleTodo(val id: TodoId) : TodoEvent
    data class DeleteTodo(val id: TodoId) : TodoEvent
    data class UpdatePriority(val id: TodoId, val priority: Priority) : TodoEvent
    data class FilterChanged(val filter: TodoFilter) : TodoEvent
    data class SortOrderChanged(val sortOrder: SortOrder) : TodoEvent
    data object ClearCompleted : TodoEvent
    data object DismissError : TodoEvent
}
