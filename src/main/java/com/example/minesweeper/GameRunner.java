package com.example.minesweeper;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/** CLI loop. Separated for testability. */
public class GameRunner {

    private final ConsoleUI ui = new ConsoleUI();
    private final MinePlacerFactory minePlacerFactory;

    public GameRunner(MinePlacerFactory factory) {
        this.minePlacerFactory = factory;
    }

    public void run(InputStream in, PrintStream out) {
        ui.printWelcome(out);
        try (Scanner sc = new Scanner(in)) {
            int size = promptSize(sc, out);
            int maxMines = (int) Math.floor(size * size * 0.35);
            int mines = promptMines(sc, out, maxMines);

            Board board = new Board(size);
            MinePlacer placer = minePlacerFactory.create(size, mines);
            board.initializeMines(placer, mines);
            Game game = new Game(board);

            out.println();
            out.println("Here is your minefield:");
            ui.printBoard(out, board);

            while (game.state() == Game.State.IN_PROGRESS) {
                out.print("Select a square to reveal (e.g. A1): ");
                if (!sc.hasNextLine()) break;
                String token = sc.nextLine();
                Position pos = ui.parsePosition(token, size);
                if (pos == null) {
                    out.println("Invalid input. Please use format like A1.");
                    continue;
                }
                Game.RevealResult result = game.reveal(pos);
                if (result.hitMine) {
                    out.println("Oh no, you detonated a mine! Game over.");
                    break;
                } else {
                    out.println("This square contains " + result.adjacentMines + " adjacent mines.");
                    out.println();
                    out.println("Here is your updated minefield:");
                    ui.printBoard(out, board);
                    if (game.state() == Game.State.WON) {
                        out.println("Congratulations, you have won the game!");
                        break;
                    }
                }
            }
            out.println("Goodbye!");
        }
    }

    private int promptSize(Scanner sc, PrintStream out) {
        int size = -1;
        while (size < 2 || size > 26) {
            out.println("Enter the size of the grid (e.g. 4 for a 4x4 grid):");
            String line = sc.nextLine();
            try {
                size = Integer.parseInt(line.trim());
                if (size < 2 || size > 26) {
                    out.println("Size must be between 2 and 26.");
                }
            } catch (NumberFormatException e) {
                out.println("Please enter a valid integer.");
            }
        }
        return size;
        }

    private int promptMines(Scanner sc, PrintStream out, int maxMines) {
        int mines = -1;
        while (mines < 0 || mines > maxMines) {
            out.println("Enter the number of mines to place on the grid (maximum is 35% of the total squares):");
            String line = sc.nextLine();
            try {
                mines = Integer.parseInt(line.trim());
                if (mines < 0 || mines > maxMines) {
                    out.println("Mines must be between 0 and " + maxMines + ".");
                }
            } catch (NumberFormatException e) {
                out.println("Please enter a valid integer.");
            }
        }
        return mines;
    }
}
