package org.example.todoapp.domain.usecase

import org.example.todoapp.domain.model.Priority
import org.example.todoapp.domain.model.Todo
import org.example.todoapp.domain.repository.TodoRepository

class AddTodoUseCase(private val repository: TodoRepository) {

    suspend operator fun invoke(
        title: String,
        description: String = "",
        priority: Priority = Priority.NORMAL
    ): Result<Todo> {
        val trimmedTitle = title.trim()

        if (trimmedTitle.isBlank()) {
            return Result.failure(IllegalArgumentException("Title cannot be empty"))
        }

        if (trimmedTitle.length > MAX_TITLE_LENGTH) {
            return Result.failure(IllegalArgumentException("Title exceeds maximum length of $MAX_TITLE_LENGTH"))
        }

        val todo = Todo(
            title = trimmedTitle,
            description = description.trim(),
            priority = priority
        )

        return repository.add(todo)
    }

    companion object {
        const val MAX_TITLE_LENGTH = 200
    }
}
