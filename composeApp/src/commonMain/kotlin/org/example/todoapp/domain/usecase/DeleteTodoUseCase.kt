package org.example.todoapp.domain.usecase

import org.example.todoapp.domain.model.TodoId
import org.example.todoapp.domain.repository.TodoRepository

class DeleteTodoUseCase(private val repository: TodoRepository) {

    suspend operator fun invoke(id: TodoId): Result<Unit> = repository.delete(id)
}
