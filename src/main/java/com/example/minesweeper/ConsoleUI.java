package com.example.minesweeper;

import java.io.PrintStream;
import java.util.Locale;

/** Presentation logic for console. */
public class ConsoleUI {

    public void printWelcome(PrintStream out) {
        out.println("Welcome to Minesweeper!");
        out.println();
    }

    public void printHeader(PrintStream out, int size) {
        StringBuilder sb = new StringBuilder();
        for (int c = 1; c <= size; c++) {
            sb.append(c);
            if (c != size) sb.append(' ');
        }
        out.println(sb.toString());
    }

    public void printBoard(PrintStream out, Board board) {
        int size = board.size();
        printHeader(out, size);
        for (int r = 0; r < size; r++) {
            char rowLabel = (char) ('A' + r);
            out.print(rowLabel + " ");
            for (int c = 0; c < size; c++) {
                Cell cell = board.cell(r, c);
                String val = "_";
                if (cell.isRevealed()) {
                    if (cell.isMine()) {
                        val = "*";
                    } else {
                        val = String.valueOf(cell.adjacentMines());
                    }
                }
                out.print(val);
                if (c != size - 1) out.print(' ');
            }
            out.println();
        }
        out.println();
    }

    /** Parses inputs like A1, d4, etc. Returns null if invalid. */
    public Position parsePosition(String token, int size) {
        if (token == null) return null;
        token = token.trim().toUpperCase(Locale.ROOT);
        if (token.length() < 2) return null;
        char rowChar = token.charAt(0);
        if (rowChar < 'A' || rowChar >= ('A' + size)) return null;
        String colStr = token.substring(1);
        try {
            int col1 = Integer.parseInt(colStr); // 1-based
            if (col1 < 1 || col1 > size) return null;
            int row = rowChar - 'A';
            int col = col1 - 1;
            return new Position(row, col);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
