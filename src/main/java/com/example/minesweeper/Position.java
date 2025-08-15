package com.example.minesweeper;

import java.util.Objects;

/** Immutable value object for a grid coordinate. */
public final class Position {
    private final int row; // 0-based
    private final int col; // 0-based

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int row() { return row; }
    public int col() { return col; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position position = (Position) o;
        return row == position.row && col == position.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        return "Position(" + row + "," + col + ")";
    }
}
