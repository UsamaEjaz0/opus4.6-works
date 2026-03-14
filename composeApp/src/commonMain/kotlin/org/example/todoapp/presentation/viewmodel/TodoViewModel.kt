package org.example.todoapp.presentation.viewmodel

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.todoapp.domain.model.Priority
import org.example.todoapp.domain.model.SortOrder
import org.example.todoapp.domain.model.TodoFilter
import org.example.todoapp.domain.model.TodoId
import org.example.todoapp.domain.usecase.AddTodoUseCase
import org.example.todoapp.domain.usecase.ClearCompletedUseCase
import org.example.todoapp.domain.usecase.DeleteTodoUseCase
import org.example.todoapp.domain.usecase.ObserveTodosUseCase
import org.example.todoapp.domain.usecase.ToggleTodoUseCase
import org.example.todoapp.presentation.model.ErrorState
import org.example.todoapp.presentation.model.TodoEvent
import org.example.todoapp.presentation.model.TodoListUiState
import org.example.todoapp.presentation.model.TodoStats
import org.example.todoapp.presentation.model.toUiState

class TodoViewModel(
    private val scope: CoroutineScope,
    private val observeTodos: ObserveTodosUseCase,
    private val addTodo: AddTodoUseCase,
    private val toggleTodo: ToggleTodoUseCase,
    private val deleteTodo: DeleteTodoUseCase,
    private val clearCompleted: ClearCompletedUseCase
) {
    private val _uiState = MutableStateFlow(TodoListUiState())
    val uiState: StateFlow<TodoListUiState> = _uiState.asStateFlow()

    private val deletingIds = MutableStateFlow<Set<TodoId>>(emptySet())

    init {
        observeTodoList()
    }

    fun onEvent(event: TodoEvent) {
        when (event) {
            is TodoEvent.InputChanged -> handleInputChanged(event.text)
            is TodoEvent.AddTodo -> handleAddTodo()
            is TodoEvent.ToggleTodo -> handleToggleTodo(event.id)
            is TodoEvent.DeleteTodo -> handleDeleteTodo(event.id)
            is TodoEvent.UpdatePriority -> handleUpdatePriority(event.id, event.priority)
            is TodoEvent.FilterChanged -> handleFilterChanged(event.filter)
            is TodoEvent.SortOrderChanged -> handleSortOrderChanged(event.sortOrder)
            is TodoEvent.ClearCompleted -> handleClearCompleted()
            is TodoEvent.DismissError -> dismissError()
        }
    }

    private fun observeTodoList() {
        observeTodos(
            filter = _uiState.value.filter,
            sortOrder = _uiState.value.sortOrder
        )
            .onStart { _uiState.update { it.copy(isLoading = true) } }
            .onEach { todos ->
                val currentDeletingIds = deletingIds.value
                val todoItems = todos.map { todo ->
                    todo.toUiState(isDeleting = todo.id in currentDeletingIds)
                }

                val stats = TodoStats(
                    total = todos.size,
                    completed = todos.count { it.isCompleted },
                    active = todos.count { !it.isCompleted }
                )

                _uiState.update { state ->
                    state.copy(
                        todos = todoItems,
                        stats = stats,
                        isLoading = false,
                        error = null
                    )
                }
            }
            .catch { error ->
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        error = ErrorState.LoadFailed(error.message ?: "Failed to load todos")
                    )
                }
            }
            .launchIn(scope)
    }

    private fun handleInputChanged(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    private fun handleAddTodo() {
        val currentInput = _uiState.value.inputText
        if (currentInput.isBlank()) return

        _uiState.update { it.copy(inputText = "") }

        scope.launch {
            addTodo(title = currentInput)
                .onFailure { error ->
                    _uiState.update { state ->
                        state.copy(
                            inputText = currentInput,
                            error = ErrorState.AddFailed(error.message ?: "Failed to add todo")
                        )
                    }
                }
        }
    }

    private fun handleToggleTodo(id: TodoId) {
        scope.launch {
            toggleTodo(id)
                .onFailure { error ->
                    _uiState.update { state ->
                        state.copy(
                            error = ErrorState.UpdateFailed(error.message ?: "Failed to update todo")
                        )
                    }
                }
        }
    }

    private fun handleDeleteTodo(id: TodoId) {
        deletingIds.update { it + id }

        scope.launch {
            deleteTodo(id)
                .onSuccess {
                    deletingIds.update { it - id }
                }
                .onFailure { error ->
                    deletingIds.update { it - id }
                    _uiState.update { state ->
                        state.copy(
                            error = ErrorState.DeleteFailed(error.message ?: "Failed to delete todo")
                        )
                    }
                }
        }
    }

    private fun handleUpdatePriority(id: TodoId, priority: Priority) {
        scope.launch {
            toggleTodo(id)
        }
    }

    private fun handleFilterChanged(filter: TodoFilter) {
        _uiState.update { it.copy(filter = filter) }
        observeTodoList()
    }

    private fun handleSortOrderChanged(sortOrder: SortOrder) {
        _uiState.update { it.copy(sortOrder = sortOrder) }
        observeTodoList()
    }

    private fun handleClearCompleted() {
        scope.launch {
            clearCompleted()
                .onFailure { error ->
                    _uiState.update { state ->
                        state.copy(
                            error = ErrorState.DeleteFailed(error.message ?: "Failed to clear completed")
                        )
                    }
                }
        }
    }

    private fun dismissError() {
        _uiState.update { it.copy(error = null) }
    }
}
