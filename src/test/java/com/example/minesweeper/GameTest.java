package com.example.minesweeper;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void hitMineLosesGame() {
        Board b = new Board(2);
        MinePlacer fixed = (board, mineCount) -> board.cell(0,0).setMine(true);
        b.initializeMines(fixed, 1);
        Game g = new Game(b);

        Game.RevealResult res = g.reveal(new Position(0,0));
        assertTrue(res.hitMine);
        assertEquals(Game.State.LOST, g.state());
    }

    @Test
    void revealAllSafeWinsGame() {
        Board b = new Board(2);
        // One mine at (0,0). Reveal other three should win.
        MinePlacer fixed = (board, mineCount) -> board.cell(0,0).setMine(true);
        b.initializeMines(fixed, 1);
        Game g = new Game(b);

        assertFalse(g.reveal(new Position(0,1)).hitMine);
        assertFalse(g.reveal(new Position(1,0)).hitMine);
        assertEquals(Game.State.IN_PROGRESS, g.state());
        assertFalse(g.reveal(new Position(1,1)).hitMine);
        assertEquals(Game.State.WON, g.state());
    }
}
