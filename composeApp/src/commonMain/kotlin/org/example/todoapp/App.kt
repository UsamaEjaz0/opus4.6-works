package org.example.todoapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import org.example.todoapp.di.AppModule
import org.example.todoapp.ui.screens.TodoScreen
import org.example.todoapp.ui.theme.TodoAppTheme

@Composable
fun App() {
    TodoAppTheme {
        val viewModel = remember { AppModule.provideTodoViewModel() }
        val uiState by viewModel.uiState.collectAsState()

        TodoScreen(
            uiState = uiState,
            onEvent = viewModel::onEvent
        )
    }
}
