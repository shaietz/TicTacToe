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

private val WinningLines = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
    listOf(0, 4, 8), listOf(2, 4, 6), // diagonals
)

/** The player with three in a row, or null if there isn't one. */
fun findWinner(board: Board): Player? {
    for ((a, b, c) in WinningLines) {
        val player = board[a]
        if (player != null && player == board[b] && player == board[c]) return player
    }
    return null
}

/** The status, calculated from the board, so the two can never disagree. */
fun gameStatus(board: Board): GameStatus {
    // The winner comes first: the ninth move can fill the board and win.
    val winner = findWinner(board)
    if (winner != null) return GameStatus.Won(winner)
    if (board.all { it != null }) return GameStatus.Draw

    // X goes first, so equal counts mean it is X's turn.
    val xCount = board.count { it == Player.X }
    val oCount = board.count { it == Player.O }
    return GameStatus.Turn(if (xCount == oCount) Player.X else Player.O)
}

/** A new board with the current player's mark at [index], or the same board if the move isn't allowed. */
fun play(board: Board, index: Int): Board {
    val status = gameStatus(board)
    if (status !is GameStatus.Turn || board[index] != null) return board
    return board.mapIndexed { i, cell -> if (i == index) status.player else cell }
}
