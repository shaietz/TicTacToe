package com.tictactoe.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.tictactoe.R
import com.tictactoe.ui.preview.ThemePreviews
import com.tictactoe.ui.theme.TicTacToeTheme
import com.tictactoe.ui.theme.spacing

/** The game. It owns the board, the only state in the app, which survives rotation. */
@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    var board by rememberSaveable { mutableStateOf(EmptyBoard) }
    GameContent(
        board = board,
        onCellClick = { index -> board = play(board, index) },
        onPlayAgain = { board = EmptyBoard },
        modifier = modifier,
    )
}

/** Draws the game for any board. Side by side when the space is wider than it is tall, stacked otherwise. */
@Composable
private fun GameContent(
    board: Board,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val status = gameStatus(board)
    val isPlaying = status is GameStatus.Turn

    BoxWithConstraints(modifier = modifier.fillMaxSize().padding(MaterialTheme.spacing.l)) {
        if (maxWidth > maxHeight) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.l),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GameBoard(board, isPlaying, onCellClick, Modifier.weight(1f, fill = false))
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.l),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    StatusText(status)
                    if (!isPlaying) PlayAgainButton(onPlayAgain)
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.l),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                StatusText(status)
                GameBoard(board, isPlaying, onCellClick, Modifier.weight(1f, fill = false))
                if (!isPlaying) PlayAgainButton(onPlayAgain)
            }
        }
    }
}

/** Whose turn it is, who won, or a draw. */
@Composable
private fun StatusText(status: GameStatus, modifier: Modifier = Modifier) {
    Text(
        text = when (status) {
            is GameStatus.Turn -> stringResource(R.string.status_turn, status.player.name)
            is GameStatus.Won -> stringResource(R.string.status_won, status.player.name)
            GameStatus.Draw -> stringResource(R.string.status_draw)
        },
        modifier = modifier,
        style = MaterialTheme.typography.headlineMedium,
        textAlign = TextAlign.Center,
    )
}

@Composable
private fun PlayAgainButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier) {
        Text(stringResource(R.string.play_again))
    }
}

/** Plays the given cells in order, starting from an empty board. For previews only. */
private fun boardAfter(vararg moves: Int): Board = moves.fold(EmptyBoard) { board, index -> play(board, index) }

@ThemePreviews
@Composable
private fun PlayingPreview() {
    TicTacToeTheme { Surface { GameContent(boardAfter(4, 0, 2), onCellClick = {}, onPlayAgain = {}) } }
}

@ThemePreviews
@Composable
private fun WonPreview() {
    TicTacToeTheme { Surface { GameContent(boardAfter(0, 3, 1, 4, 2), onCellClick = {}, onPlayAgain = {}) } }
}

@ThemePreviews
@Composable
private fun DrawPreview() {
    TicTacToeTheme { Surface { GameContent(boardAfter(0, 1, 2, 4, 3, 5, 7, 6, 8), onCellClick = {}, onPlayAgain = {}) } }
}
