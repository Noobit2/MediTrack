package com.meditrack.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** One full set of app colours. There is a dark set and a light set. */
@Immutable
class AppColors(
    val primary: Color,
    val primaryOn: Color,       // text/icons on top of primary
    val primaryLight: Color,
    val success: Color,
    val successLight: Color,
    val warning: Color,
    val warningLight: Color,
    val danger: Color,
    val dangerLight: Color,
    val ink: Color,
    val muted: Color,
    val background: Color,
    val cardSurface: Color,     // cards, text fields, chips
    val navSurface: Color,      // bottom navigation bar
    val outline: Color
)

val DarkAppColors = AppColors(
    primary = Color(0xFF7BDC9A), primaryOn = Color(0xFF06230F), primaryLight = Color(0xFF1B3A27),
    success = Color(0xFF7BDC9A), successLight = Color(0xFF1B3A27),
    warning = Color(0xFFF5C060), warningLight = Color(0xFF3A2F14),
    danger = Color(0xFFFF9A9A), dangerLight = Color(0xFF3A2022),
    ink = Color(0xFFE8F3EC), muted = Color(0xFF9DB8A8),
    background = Color(0xFF0E1A14), cardSurface = Color(0xFF16261D),
    navSurface = Color(0xFF0B140F), outline = Color(0xFF27402F)
)

val LightAppColors = AppColors(
    primary = Color(0xFF1B7F47), primaryOn = Color(0xFFFFFFFF), primaryLight = Color(0xFFDDF1E3),
    success = Color(0xFF1B7A40), successLight = Color(0xFFE0F4E7),
    warning = Color(0xFF8A5300), warningLight = Color(0xFFFDF0D5),
    danger = Color(0xFFB3261E), dangerLight = Color(0xFFFCE8E6),
    ink = Color(0xFF12261B), muted = Color(0xFF4B6657),
    background = Color(0xFFF1F6F2), cardSurface = Color(0xFFFFFFFF),
    navSurface = Color(0xFFFFFFFF), outline = Color(0xFFD3E2D8)
)

val LocalAppColors = staticCompositionLocalOf { DarkAppColors }

// The screens keep using these names (Primary, Ink, ...). They now return the
// light or dark colour automatically, depending on the current theme.
val Primary: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.primary
val PrimaryOn: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.primaryOn
val PrimaryLight: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.primaryLight
val Success: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.success
val SuccessLight: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.successLight
val Warning: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.warning
val WarningLight: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.warningLight
val Danger: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.danger
val DangerLight: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.dangerLight
val Ink: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.ink
val Muted: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.muted
val Background: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.background
val CardSurface: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.cardSurface
val NavSurface: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.navSurface
val Outline: Color @Composable @ReadOnlyComposable get() = LocalAppColors.current.outline
