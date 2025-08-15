package com.example.minesweeper;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void computesAdjacencyCounts() {
        Board b = new Board(3);
        // Fixed mine layout: mines at (0,0) and (1,1)
        MinePlacer fixed = (board, mineCount) -> {
            board.cell(0,0).setMine(true);
            board.cell(1,1).setMine(true);
        };
        b.initializeMines(fixed, 2);

        assertTrue(b.cell(0,0).isMine());
        assertTrue(b.cell(1,1).isMine());

        // Correct counts around the mines
        assertEquals(2, b.cell(0,1).adjacentMines());
        assertEquals(2, b.cell(1,0).adjacentMines());
        assertEquals(1, b.cell(0,2).adjacentMines());
        assertEquals(1, b.cell(1,2).adjacentMines());
        assertEquals(1, b.cell(2,0).adjacentMines());
        assertEquals(1, b.cell(2,2).adjacentMines());
    }

    @Test
    void floodFillRevealsZerosAndNeighbors() {
        Board b = new Board(3);
        // One mine at (2,2). Revealing A1 floods most cells and wins.
        MinePlacer fixed = (board, mineCount) -> board.cell(2,2).setMine(true);
        b.initializeMines(fixed, 1);

        Game g = new Game(b);
        Game.RevealResult res = g.reveal(new Position(0,0));
        assertFalse(res.hitMine);
        assertTrue(res.newlyRevealed.size() > 1);
        // With only one mine at (2,2), the zero-region expansion reveals all other cells.
        assertEquals(Game.State.WON, g.state());
    }
}
