package org.example.todoapp.domain.usecase

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.example.todoapp.domain.model.SortOrder
import org.example.todoapp.domain.model.Todo
import org.example.todoapp.domain.model.TodoFilter
import org.example.todoapp.domain.model.sorted
import org.example.todoapp.domain.repository.TodoRepository

class ObserveTodosUseCase(private val repository: TodoRepository) {

    operator fun invoke(
        filter: TodoFilter = TodoFilter.All,
        sortOrder: SortOrder = SortOrder.CREATED_DESC
    ): Flow<List<Todo>> = repository.observeAll()
        .map { todos -> filter.apply(todos).sorted(sortOrder) }
}
