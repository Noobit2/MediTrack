package com.meditrack.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.text.TextStyle

private fun colorSchemeFor(c: AppColors, dark: Boolean): ColorScheme =
    if (dark) {
        darkColorScheme(
            primary = c.primary, onPrimary = c.primaryOn,
            primaryContainer = c.primaryLight, onPrimaryContainer = c.primary,
            background = c.background, onBackground = c.ink,
            surface = c.cardSurface, onSurface = c.ink,
            surfaceVariant = c.cardSurface, onSurfaceVariant = c.muted,
            surfaceContainer = c.cardSurface, surfaceContainerHigh = c.cardSurface,
            surfaceContainerHighest = c.cardSurface,
            error = c.danger, outline = c.outline
        )
    } else {
        lightColorScheme(
            primary = c.primary, onPrimary = c.primaryOn,
            primaryContainer = c.primaryLight, onPrimaryContainer = c.primary,
            background = c.background, onBackground = c.ink,
            surface = c.cardSurface, onSurface = c.ink,
            surfaceVariant = c.cardSurface, onSurfaceVariant = c.muted,
            surfaceContainer = c.cardSurface, surfaceContainerHigh = c.cardSurface,
            surfaceContainerHighest = c.cardSurface,
            error = c.danger, outline = c.outline
        )
    }

@Composable
fun MediTrackTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    val colors = if (darkTheme) DarkAppColors else LightAppColors
    CompositionLocalProvider(LocalAppColors provides colors) {
        MaterialTheme(
            colorScheme = colorSchemeFor(colors, darkTheme),
            typography = AppTypography
        ) {
            // Makes every Text use the Lexend font unless it sets its own.
            ProvideTextStyle(TextStyle(fontFamily = AppFontFamily)) {
                content()
            }
        }
    }
}
