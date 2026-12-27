package com.tictactoe.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** The gaps the app uses. Screens read them as MaterialTheme.spacing.m, never as 16.dp. */
data class Spacing(
    val s: Dp = 8.dp,
    val m: Dp = 16.dp,
    val l: Dp = 24.dp,
)

/** Carries the spacing down to every composable inside TicTacToeTheme. */
val LocalSpacing = staticCompositionLocalOf { Spacing() }

/** Lets us write MaterialTheme.spacing, next to MaterialTheme.colorScheme and typography. */
val MaterialTheme.spacing: Spacing
    @Composable get() = LocalSpacing.current
