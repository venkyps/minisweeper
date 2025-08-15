package com.example.minesweeper;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

/** End-to-end test that injects a fixed mine layout and simulates user input. */
class EndToEndTest {

    @Test
    void playSmallGameDeterministically() {
        // Size 3, mines 1 at (2,2). User reveals B2 (numbered, no flood win), then C3 (hit mine).
        MinePlacerFactory fixedFactory = (size, count) -> (board, mineCount) -> board.cell(2,2).setMine(true);
        GameRunner runner = new GameRunner(fixedFactory);

        String input = String.join(System.lineSeparator(),
                "3",     // size
                "1",     // mine count
                "B2",    // adjacent to the mine; prevents instant win
                "C3"     // hit mine
        ) + System.lineSeparator();

        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        runner.run(in, new java.io.PrintStream(out, true, StandardCharsets.UTF_8));

        String output = out.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Welcome to Minesweeper!"));
        assertTrue(output.contains("Here is your minefield:"));
        assertTrue(output.contains("This square contains"));
        assertTrue(output.contains("Oh no, you detonated a mine! Game over."));
        assertTrue(output.contains("Goodbye!"));
    }
}
