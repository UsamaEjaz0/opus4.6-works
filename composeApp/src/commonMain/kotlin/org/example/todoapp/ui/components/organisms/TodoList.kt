package org.example.todoapp.ui.components.organisms

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.example.todoapp.domain.model.TodoId
import org.example.todoapp.presentation.model.TodoItemUiState
import org.example.todoapp.ui.theme.Spacing

@Composable
fun TodoList(
    todos: List<TodoItemUiState>,
    onToggleComplete: (TodoId) -> Unit,
    onDelete: (TodoId) -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues = PaddingValues(vertical = Spacing.small)
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        state = listState,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(Spacing.small)
    ) {
        items(
            items = todos,
            key = { it.id.value }
        ) { todo ->
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(animationSpec = tween(300)) +
                        slideInVertically(animationSpec = tween(300)) { -it / 2 },
                exit = fadeOut(animationSpec = tween(200)) +
                        slideOutVertically(animationSpec = tween(200)) { it / 2 }
            ) {
                TodoCard(
                    todo = todo,
                    onToggleComplete = { onToggleComplete(todo.id) },
                    onDelete = { onDelete(todo.id) }
                )
            }
        }
    }
}
