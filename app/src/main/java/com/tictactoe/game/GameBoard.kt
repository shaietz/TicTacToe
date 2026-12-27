package com.tictactoe.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tictactoe.ui.preview.ThemePreviews
import com.tictactoe.ui.theme.TicTacToeTheme
import com.tictactoe.ui.theme.spacing

/** The 3x3 board. It reports which cell was tapped and leaves the rules to Game.kt. */
@Composable
fun GameBoard(
    board: Board,
    enabled: Boolean,
    onCellClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .widthIn(max = 480.dp)
            .aspectRatio(1f),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
    ) {
        for (row in 0..2) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
            ) {
                for (column in 0..2) {
                    val index = row * 3 + column
                    Cell(
                        player = board[index],
                        enabled = enabled,
                        onClick = { onCellClick(index) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                    )
                }
            }
        }
    }
}

/** One cell: X, O or empty. Only an empty cell can be tapped, and only while the game is on. */
@Composable
private fun Cell(
    player: Player?,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled && player == null,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant,
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (player != null) {
                Text(
                    text = player.name,
                    style = MaterialTheme.typography.displayMedium,
                    color = when (player) {
                        Player.X -> MaterialTheme.colorScheme.primary
                        Player.O -> MaterialTheme.colorScheme.tertiary
                    },
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun GameBoardPreview() {
    TicTacToeTheme {
        Surface {
            GameBoard(
                board = play(play(play(EmptyBoard, 4), 0), 2),
                enabled = true,
                onCellClick = {},
            )
        }
    }
}
