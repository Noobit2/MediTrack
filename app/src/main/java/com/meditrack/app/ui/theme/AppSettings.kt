package com.meditrack.app.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import com.meditrack.app.data.Prefs

enum class ThemeMode(val key: String, val label: String) {
    SYSTEM("system", "System"),
    LIGHT("light", "Light"),
    DARK("dark", "Dark");

    companion object {
        fun from(key: String) = entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}

/** Settings the UI reacts to straight away. They are saved in [Prefs] too. */
class AppSettings(private val prefs: Prefs) {
    var themeMode by mutableStateOf(ThemeMode.from(prefs.themeMode))
        private set

    fun updateThemeMode(mode: ThemeMode) {
        themeMode = mode
        prefs.themeMode = mode.key
    }
}

val LocalAppSettings = staticCompositionLocalOf<AppSettings> {
    error("AppSettings not provided")
}
