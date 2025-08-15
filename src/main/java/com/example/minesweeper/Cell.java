package com.example.minesweeper;

/** Represents a single cell on the board. */
class Cell {
    private boolean mine;
    private boolean revealed;
    private int adjacentMines;

    public boolean isMine() { return mine; }
    public boolean isRevealed() { return revealed; }
    public int adjacentMines() { return adjacentMines; }

    void setMine(boolean mine) { this.mine = mine; }
    void setRevealed(boolean revealed) { this.revealed = revealed; }
    void setAdjacentMines(int count) { this.adjacentMines = count; }
}
