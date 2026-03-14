package org.example.todoapp.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.example.todoapp.domain.model.Todo
import org.example.todoapp.domain.model.TodoId
import org.example.todoapp.domain.repository.TodoRepository

class InMemoryTodoRepository : TodoRepository {

    private val mutex = Mutex()
    private val _todos = MutableStateFlow<List<Todo>>(emptyList())

    override fun observeAll(): Flow<List<Todo>> = _todos.asStateFlow()

    override suspend fun getById(id: TodoId): Todo? = mutex.withLock {
        _todos.value.find { it.id == id }
    }

    override suspend fun add(todo: Todo): Result<Todo> = runCatching {
        mutex.withLock {
            _todos.update { current ->
                if (current.any { it.id == todo.id }) {
                    throw IllegalStateException("Todo with id ${todo.id.value} already exists")
                }
                current + todo
            }
            todo
        }
    }

    override suspend fun update(todo: Todo): Result<Todo> = runCatching {
        mutex.withLock {
            _todos.update { current ->
                val index = current.indexOfFirst { it.id == todo.id }
                if (index == -1) {
                    throw NoSuchElementException("Todo not found: ${todo.id.value}")
                }
                current.toMutableList().apply { this[index] = todo }
            }
            todo
        }
    }

    override suspend fun delete(id: TodoId): Result<Unit> = runCatching {
        mutex.withLock {
            _todos.update { current ->
                val newList = current.filter { it.id != id }
                if (newList.size == current.size) {
                    throw NoSuchElementException("Todo not found: ${id.value}")
                }
                newList
            }
        }
    }

    override suspend fun deleteCompleted(): Result<Int> = runCatching {
        mutex.withLock {
            var deletedCount = 0
            _todos.update { current ->
                val (completed, active) = current.partition { it.isCompleted }
                deletedCount = completed.size
                active
            }
            deletedCount
        }
    }
}
