package org.example.todoapp.ui.components.molecules

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.example.todoapp.presentation.model.TodoStats
import org.example.todoapp.ui.theme.Spacing

@Composable
fun StatsBar(
    stats: TodoStats,
    onClearCompleted: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.small),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AnimatedContent(
            targetState = stats,
            transitionSpec = {
                (fadeIn(animationSpec = tween(200)) + slideInVertically { -it / 2 })
                    .togetherWith(fadeOut(animationSpec = tween(200)) + slideOutVertically { it / 2 })
            },
            label = "stats_animation"
        ) { currentStats ->
            Text(
                text = buildString {
                    append("${currentStats.active} item${if (currentStats.active != 1) "s" else ""} left")
                    if (currentStats.completed > 0) {
                        append(" • ${currentStats.completed} done")
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (stats.completed > 0) {
            TextButton(
                onClick = onClearCompleted
            ) {
                Text(
                    text = "Clear completed",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
