package com.tictactoe.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Light theme. X uses primary (blue), O uses tertiary (orange), a cell uses surfaceVariant. */
val LightColors = lightColorScheme(
    primary = Color(0xFF1F5FA8),
    onPrimary = Color(0xFFFFFFFF),
    tertiary = Color(0xFFA8441F),
    background = Color(0xFFFAFAFD),
    onBackground = Color(0xFF1A1C20),
    surface = Color(0xFFFAFAFD),
    onSurface = Color(0xFF1A1C20),
    surfaceVariant = Color(0xFFE6E9F0),
)

/** Dark theme: the same roles, with lighter marks on dark cells. */
val DarkColors = darkColorScheme(
    primary = Color(0xFFA6C8FF),
    onPrimary = Color(0xFF00315F),
    tertiary = Color(0xFFFFB59A),
    background = Color(0xFF111318),
    onBackground = Color(0xFFE2E2E9),
    surface = Color(0xFF111318),
    onSurface = Color(0xFFE2E2E9),
    surfaceVariant = Color(0xFF282B33),
)
