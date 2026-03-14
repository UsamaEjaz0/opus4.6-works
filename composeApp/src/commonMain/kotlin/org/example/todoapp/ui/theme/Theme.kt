package org.example.todoapp.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.foundation.shape.RoundedCornerShape

val LocalSpacing = staticCompositionLocalOf { Spacing }
val LocalElevation = staticCompositionLocalOf { Elevation }

private val LightColorScheme = lightColorScheme(
    primary = TodoColors.Primary,
    onPrimary = TodoColors.OnPrimary,
    primaryContainer = TodoColors.PrimaryContainer,
    onPrimaryContainer = TodoColors.OnPrimaryContainer,
    secondary = TodoColors.Secondary,
    onSecondary = TodoColors.OnSecondary,
    secondaryContainer = TodoColors.SecondaryContainer,
    onSecondaryContainer = TodoColors.OnSecondaryContainer,
    tertiary = TodoColors.Tertiary,
    onTertiary = TodoColors.OnTertiary,
    tertiaryContainer = TodoColors.TertiaryContainer,
    onTertiaryContainer = TodoColors.OnTertiaryContainer,
    background = TodoColors.Background,
    onBackground = TodoColors.OnBackground,
    surface = TodoColors.Surface,
    onSurface = TodoColors.OnSurface,
    surfaceVariant = TodoColors.SurfaceVariant,
    onSurfaceVariant = TodoColors.OnSurfaceVariant,
    surfaceTint = TodoColors.SurfaceTint,
    error = TodoColors.Error,
    onError = TodoColors.OnError,
    errorContainer = TodoColors.ErrorContainer,
    onErrorContainer = TodoColors.OnErrorContainer,
    outline = TodoColors.Outline,
    outlineVariant = TodoColors.OutlineVariant
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(Radius.small),
    small = RoundedCornerShape(Radius.medium),
    medium = RoundedCornerShape(Radius.large),
    large = RoundedCornerShape(Radius.extraLarge),
    extraLarge = RoundedCornerShape(Radius.extraLarge)
)

@Composable
fun TodoAppTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalSpacing provides Spacing,
        LocalElevation provides Elevation
    ) {
        MaterialTheme(
            colorScheme = LightColorScheme,
            shapes = AppShapes,
            content = content
        )
    }
}
