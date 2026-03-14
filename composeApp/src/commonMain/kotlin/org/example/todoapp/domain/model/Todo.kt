package org.example.todoapp.domain.model

import androidx.compose.runtime.Immutable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Immutable
data class Todo @OptIn(ExperimentalUuidApi::class) constructor(
    val id: TodoId = TodoId.generate(),
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.NORMAL,
    val createdAt: Long = currentTimeMillis(),
    val completedAt: Long? = null
) {
    init {
        require(title.isNotBlank()) { "Todo title cannot be blank" }
    }

    fun toggleCompletion(): Todo = copy(
        isCompleted = !isCompleted,
        completedAt = if (!isCompleted) currentTimeMillis() else null
    )

    fun updateTitle(newTitle: String): Todo {
        require(newTitle.isNotBlank()) { "Todo title cannot be blank" }
        return copy(title = newTitle)
    }

    fun updatePriority(newPriority: Priority): Todo = copy(priority = newPriority)
}

@JvmInline
value class TodoId(val value: String) {
    companion object {
        @OptIn(ExperimentalUuidApi::class)
        fun generate(): TodoId = TodoId(Uuid.random().toString())
    }
}

enum class Priority(val weight: Int) {
    LOW(0),
    NORMAL(1),
    HIGH(2),
    URGENT(3)
}

expect fun currentTimeMillis(): Long
