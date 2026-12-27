package com.tictactoe.game

/** The two players. X goes first. */
enum class Player { X, O }

/** The 9 cells, row by row: 0-2 top, 3-5 middle, 6-8 bottom. An empty cell is null. */
typealias Board = List<Player?>

val EmptyBoard: Board = List(9) { null }

/** What the board means right now: someone's turn, a win or a draw. */
sealed interface GameStatus {
    data class Turn(val player: Player) : GameStatus
    data class Won(val player: Player) : GameStatus
    data object Draw : GameStatus
}

/** The player with three in a row, or null if there isn't one. */
fun findWinner(board: Board): Player? = TODO("Step 2")

/** The status, calculated from the board, so the two can never disagree. */
fun gameStatus(board: Board): GameStatus = TODO("Step 2")

/** A new board with the current player's mark at [index], or the same board if the move isn't allowed. */
fun play(board: Board, index: Int): Board = TODO("Step 2")
