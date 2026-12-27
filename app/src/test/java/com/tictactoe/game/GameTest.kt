package com.tictactoe.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class GameTest {

    /** Builds a board from text, row by row: "XO. .X. ..O". A dot is an empty cell. */
    private fun board(cells: String): Board =
        cells.filter { it != ' ' }.map { cell ->
            when (cell) {
                'X' -> Player.X
                'O' -> Player.O
                else -> null
            }
        }

    @Test
    fun xGoesFirst() {
        assertEquals(GameStatus.Turn(Player.X), gameStatus(EmptyBoard))
    }

    @Test
    fun turnsAlternate() {
        val afterOneMove = play(EmptyBoard, 0)
        val afterTwoMoves = play(afterOneMove, 1)

        assertEquals(GameStatus.Turn(Player.O), gameStatus(afterOneMove))
        assertEquals(GameStatus.Turn(Player.X), gameStatus(afterTwoMoves))
    }

    @Test
    fun aMovePlacesTheCurrentPlayersMark() {
        assertEquals(board("... .X. ..."), play(EmptyBoard, 4))
        assertEquals(board("... .X. ..O"), play(board("... .X. ..."), 8))
    }

    @Test
    fun allEightLinesWinForBothPlayers() {
        val lines = listOf(
            "### ... ...", "... ### ...", "... ... ###", // rows
            "#.. #.. #..", ".#. .#. .#.", "..# ..# ..#", // columns
            "#.. .#. ..#", "..# .#. #..", // diagonals
        )
        for (line in lines) {
            assertEquals(line, Player.X, findWinner(board(line.replace('#', 'X'))))
            assertEquals(line, Player.O, findWinner(board(line.replace('#', 'O'))))
        }
    }

    @Test
    fun noThreeInARowMeansNoWinner() {
        assertNull(findWinner(EmptyBoard))
        assertNull(findWinner(board("XX. OO. ...")))
        assertNull(findWinner(board("XXO ... ...")))
    }

    @Test
    fun threeInARowEndsTheGame() {
        assertEquals(GameStatus.Won(Player.X), gameStatus(board("XXX OO. ...")))
        assertEquals(GameStatus.Won(Player.O), gameStatus(board("OOO XX. X..")))
    }

    @Test
    fun fullBoardWithoutAWinnerIsADraw() {
        assertEquals(GameStatus.Draw, gameStatus(board("XOX XOO OXX")))
    }

    @Test
    fun winningOnTheLastMoveIsNotADraw() {
        val lastMove = play(board("XOX OXO OX."), 8)

        assertEquals(GameStatus.Won(Player.X), gameStatus(lastMove))
    }

    @Test
    fun takenCellIgnoresTheMove() {
        val board = board("X.. ... ...")

        assertEquals(board, play(board, 0))
    }

    @Test
    fun finishedGameIgnoresMoves() {
        val xWon = board("XXX OO. ...")

        assertEquals(xWon, play(xWon, 5))
    }

    @Test
    fun playDoesNotChangeTheOriginalBoard() {
        val original = board("X.. ... ...")
        play(original, 1)

        assertEquals(board("X.. ... ..."), original)
    }
}
