package com.example.minesweeper;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Holds the grid and provides reveal logic. */
public class Board {
    private final int size;
    private final Cell[][] grid;

    public Board(int size) {
        if (size < 2 || size > 26) {
            throw new IllegalArgumentException("Board size must be between 2 and 26 (inclusive).");
        }
        this.size = size;
        this.grid = new Cell[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    public int size() { return size; }

    Cell cell(int row, int col) { return grid[row][col]; }

    public boolean inBounds(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    /** Place mines via strategy and compute adjacency counts. */
    public void initializeMines(MinePlacer placer, int mineCount) {
        placer.placeMines(this, mineCount);
        computeAdjacency();
    }

    private void computeAdjacency() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (cell(r, c).isMine()) {
                    cell(r, c).setAdjacentMines(-1);
                    continue;
                }
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;
                        int nr = r + dr, nc = c + dc;
                        if (inBounds(nr, nc) && cell(nr, nc).isMine()) count++;
                    }
                }
                cell(r, c).setAdjacentMines(count);
            }
        }
    }

    /** Reveal a cell; if it's zero-adjacent, flood-fill to neighbors. Returns list of newly revealed positions. */
    public List<Position> reveal(Position pos) {
        int r = pos.row();
        int c = pos.col();
        if (!inBounds(r, c)) throw new IllegalArgumentException("Position out of bounds: " + pos);
        List<Position> revealed = new ArrayList<>();
        Cell start = cell(r, c);
        if (start.isRevealed()) return revealed;

        Deque<Position> stack = new ArrayDeque<>();
        stack.push(pos);

        while (!stack.isEmpty()) {
            Position p = stack.pop();
            int pr = p.row(), pc = p.col();
            Cell current = cell(pr, pc);
            if (current.isRevealed()) continue;
            current.setRevealed(true);
            revealed.add(p);

            if (!current.isMine() && current.adjacentMines() == 0) {
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;
                        int nr = pr + dr, nc = pc + dc;
                        if (inBounds(nr, nc) && !cell(nr, nc).isRevealed() && !cell(nr, nc).isMine()) {
                            stack.push(new Position(nr, nc));
                        }
                    }
                }
            }
        }
        return revealed;
    }

    public boolean allSafeRevealed() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Cell cell = cell(r, c);
                if (!cell.isMine() && !cell.isRevealed()) return false;
            }
        }
        return true;
    }
}
