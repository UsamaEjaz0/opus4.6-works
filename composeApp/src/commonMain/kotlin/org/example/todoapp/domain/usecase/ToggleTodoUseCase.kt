package org.example.todoapp.domain.usecase

import org.example.todoapp.domain.model.Todo
import org.example.todoapp.domain.model.TodoId
import org.example.todoapp.domain.repository.TodoRepository

class ToggleTodoUseCase(private val repository: TodoRepository) {

    suspend operator fun invoke(id: TodoId): Result<Todo> {
        val existing = repository.getById(id)
            ?: return Result.failure(NoSuchElementException("Todo not found: ${id.value}"))

        val updated = existing.toggleCompletion()
        return repository.update(updated)
    }
}
