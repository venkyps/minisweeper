package com.example.minesweeper;

import java.util.List;

public class Game {
    public enum State { IN_PROGRESS, WON, LOST }

    public static final class RevealResult {
        public final boolean hitMine;
        public final int adjacentMines; // for the chosen cell
        public final List<Position> newlyRevealed;

        RevealResult(boolean hitMine, int adjacentMines, List<Position> newlyRevealed) {
            this.hitMine = hitMine;
            this.adjacentMines = adjacentMines;
            this.newlyRevealed = newlyRevealed;
        }
    }

    private final Board board;
    private State state;

    public Game(Board board) {
        this.board = board;
        this.state = State.IN_PROGRESS;
    }

    public State state() { return state; }
    public Board board() { return board; }

    public RevealResult reveal(Position pos) {
        if (state != State.IN_PROGRESS) {
            throw new IllegalStateException("Game is already over.");
        }
        Cell target = board.cell(pos.row(), pos.col());
        if (target.isMine()) {
            target.setRevealed(true);
            state = State.LOST;
            return new RevealResult(true, -1, List.of(pos));
        }
        List<Position> revealed = board.reveal(pos);
        int adj = board.cell(pos.row(), pos.col()).adjacentMines();
        if (board.allSafeRevealed()) {
            state = State.WON;
        }
        return new RevealResult(false, adj, revealed);
    }
}
