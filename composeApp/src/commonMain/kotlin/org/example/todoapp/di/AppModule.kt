package org.example.todoapp.di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.example.todoapp.data.repository.InMemoryTodoRepository
import org.example.todoapp.domain.repository.TodoRepository
import org.example.todoapp.domain.usecase.AddTodoUseCase
import org.example.todoapp.domain.usecase.ClearCompletedUseCase
import org.example.todoapp.domain.usecase.DeleteTodoUseCase
import org.example.todoapp.domain.usecase.ObserveTodosUseCase
import org.example.todoapp.domain.usecase.ToggleTodoUseCase
import org.example.todoapp.presentation.viewmodel.TodoViewModel

object AppModule {

    private val applicationScope: CoroutineScope by lazy {
        CoroutineScope(SupervisorJob() + Dispatchers.Default)
    }

    private val todoRepository: TodoRepository by lazy {
        InMemoryTodoRepository()
    }

    private val observeTodosUseCase: ObserveTodosUseCase by lazy {
        ObserveTodosUseCase(todoRepository)
    }

    private val addTodoUseCase: AddTodoUseCase by lazy {
        AddTodoUseCase(todoRepository)
    }

    private val toggleTodoUseCase: ToggleTodoUseCase by lazy {
        ToggleTodoUseCase(todoRepository)
    }

    private val deleteTodoUseCase: DeleteTodoUseCase by lazy {
        DeleteTodoUseCase(todoRepository)
    }

    private val clearCompletedUseCase: ClearCompletedUseCase by lazy {
        ClearCompletedUseCase(todoRepository)
    }

    fun provideTodoViewModel(scope: CoroutineScope = applicationScope): TodoViewModel {
        return TodoViewModel(
            scope = scope,
            observeTodos = observeTodosUseCase,
            addTodo = addTodoUseCase,
            toggleTodo = toggleTodoUseCase,
            deleteTodo = deleteTodoUseCase,
            clearCompleted = clearCompletedUseCase
        )
    }
}
