package org.example.todoapp.ui.components.molecules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.example.todoapp.domain.model.TodoFilter
import org.example.todoapp.ui.components.atoms.FilterChip
import org.example.todoapp.ui.theme.Spacing

@Composable
fun FilterBar(
    currentFilter: TodoFilter,
    onFilterChange: (TodoFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.small, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FilterChip(
            label = "All",
            selected = currentFilter is TodoFilter.All,
            onClick = { onFilterChange(TodoFilter.All) }
        )

        FilterChip(
            label = "Active",
            selected = currentFilter is TodoFilter.Active,
            onClick = { onFilterChange(TodoFilter.Active) }
        )

        FilterChip(
            label = "Completed",
            selected = currentFilter is TodoFilter.Completed,
            onClick = { onFilterChange(TodoFilter.Completed) }
        )
    }
}
