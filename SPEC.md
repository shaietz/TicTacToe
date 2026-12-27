# Tic Tac Toe: Spec

A game for two players on one Android device.

## Rules
- 3x3 board. X goes first, then turns alternate.
- Tapping an empty cell places the current player's mark.
- Taken cells, and all cells after the game ends, ignore taps.
- Three in a row (row, column or diagonal) wins.
- A full board with no winner is a draw.

## Screen
- One screen: status text, board, "Play again" button.
- Status shows whose turn it is, or X wins / O wins / Draw.
- "Play again" appears only when the game ends. It clears the board, and X starts.

## State
- Only the board is stored: an immutable list of 9 cells, in `rememberSaveable`.
- Turn and result are calculated from the board, so they can't contradict it.
- Rotating the phone keeps the game.

## Tech
- Kotlin, Jetpack Compose, Material 3. No XML layouts. Min SDK 33.
- Game logic is pure functions with unit tests.
- English and Hebrew, light and dark theme.

## Out of scope
- Computer opponent, online play, scores, undo, move history.
