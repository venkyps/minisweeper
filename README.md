# Minesweeper (Java 11, Maven, JUnit 5)

Production-quality CLI Minesweeper with SOLID design, small classes, and full tests.

## Requirements
- Java 11+
- Maven 3.6+
- macOS, Linux, or Windows

## Build & Test
```bash
mvn clean test
```

## Run (packaged JAR)
```bash
mvn -q -DskipTests package
java -jar target/minesweeper-1.0.1.jar
```

## One-liner run (no JAR)
```bash
mvn -q -DskipTests exec:java
```

## How to play (CLI)
- Rows are **A..Z**, columns **1..N** (e.g., `B2`, `d4`).
- Max mines = **floor(35% of N*N)**; invalid input will re-prompt.
- Revealing a `0` **auto-expands** neighbors (flood-fill). This can instantly win small boards—this is expected Minesweeper behavior.

### Sample (loss)
```
Welcome to Minesweeper!

Enter the size of the grid (e.g. 4 for a 4x4 grid):
3
Enter the number of mines to place on the grid (maximum is 35% of the total squares):
1

Here is your minefield:
1 2 3
A _ _ _
B _ _ _
C _ _ _

Select a square to reveal (e.g. A1): B2
This square contains 1 adjacent mines.

Here is your updated minefield:
1 2 3
A _ _ _
B _ 1 _
C _ _ _

Select a square to reveal (e.g. A1): C3
Oh no, you detonated a mine! Game over.
Goodbye!
```

### Sample (win via flood-fill)
```
Welcome to Minesweeper!

Enter the size of the grid (e.g. 4 for a 4x4 grid):
3
Enter the number of mines to place on the grid (maximum is 35% of the total squares):
1

Here is your minefield:
1 2 3
A _ _ _
B _ _ _
C _ _ _

Select a square to reveal (e.g. A1): A1
This square contains 0 adjacent mines.

Here is your updated minefield:
1 2 3
A 0 0 0
B 0 0 1
C 0 1 _

Congratulations, you have won the game!
Goodbye!
```

## Design Overview
- **Domain**: `Position` (value object), `Cell`, `Board` (grid + adjacency + flood), `Game` (state machine).
- **Abstraction**: `MinePlacer` strategy + `RandomMinePlacer`; `MinePlacerFactory` for CLI injection & test determinism.
- **UI**: `ConsoleUI` (rendering/parsing), `GameRunner` (loop), `MinesweeperApp` (main).
- **Rules**: size **2..26**, mines ≤ **35%** of grid.
- **Tests**: unit (adjacency, flood, win/lose) + end-to-end (fixed mines + I/O).

## Assumptions
- No flagging (not requested).
- Print `0` for empty squares.
- On loss, print message and exit cleanly.
