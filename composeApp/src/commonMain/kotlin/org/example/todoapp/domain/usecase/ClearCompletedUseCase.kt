package org.example.todoapp.domain.usecase

import org.example.todoapp.domain.repository.TodoRepository

class ClearCompletedUseCase(private val repository: TodoRepository) {

    suspend operator fun invoke(): Result<Int> = repository.deleteCompleted()
}
