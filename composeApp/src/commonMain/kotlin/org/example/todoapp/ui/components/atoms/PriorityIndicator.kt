package org.example.todoapp.ui.components.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.todoapp.domain.model.Priority
import org.example.todoapp.ui.theme.TodoColors

@Composable
fun PriorityIndicator(
    priority: Priority,
    modifier: Modifier = Modifier,
    showLabel: Boolean = false
) {
    val color = priority.toColor()
    val label = priority.toLabel()

    if (showLabel) {
        Box(
            modifier = modifier
                .clip(MaterialTheme.shapes.small)
                .background(color.copy(alpha = 0.15f))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = color,
                fontWeight = FontWeight.Medium
            )
        }
    } else {
        Box(
            modifier = modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
    }
}

private fun Priority.toColor(): Color = when (this) {
    Priority.LOW -> TodoColors.Priority.Low
    Priority.NORMAL -> TodoColors.Priority.Normal
    Priority.HIGH -> TodoColors.Priority.High
    Priority.URGENT -> TodoColors.Priority.Urgent
}

private fun Priority.toLabel(): String = when (this) {
    Priority.LOW -> "Low"
    Priority.NORMAL -> "Normal"
    Priority.HIGH -> "High"
    Priority.URGENT -> "Urgent"
}
