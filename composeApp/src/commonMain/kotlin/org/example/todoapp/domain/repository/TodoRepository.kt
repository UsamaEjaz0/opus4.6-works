package org.example.todoapp.domain.repository

import kotlinx.coroutines.flow.Flow
import org.example.todoapp.domain.model.Todo
import org.example.todoapp.domain.model.TodoId

interface TodoRepository {
    fun observeAll(): Flow<List<Todo>>
    suspend fun getById(id: TodoId): Todo?
    suspend fun add(todo: Todo): Result<Todo>
    suspend fun update(todo: Todo): Result<Todo>
    suspend fun delete(id: TodoId): Result<Unit>
    suspend fun deleteCompleted(): Result<Int>
}
