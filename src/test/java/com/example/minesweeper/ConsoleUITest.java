package com.example.minesweeper;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConsoleUITest {

    @Test
    void parsesValidPositions() {
        ConsoleUI ui = new ConsoleUI();
        assertEquals(new Position(0,0), ui.parsePosition("A1", 4));
        assertEquals(new Position(3,3), ui.parsePosition("d4", 4));
        assertNull(ui.parsePosition("Z1", 4));
        assertNull(ui.parsePosition("A0", 4));
        assertNull(ui.parsePosition("A5", 4));
        assertNull(ui.parsePosition("1A", 4));
        assertNull(ui.parsePosition("", 4));
    }
}
