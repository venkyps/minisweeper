package com.example.minesweeper;

public class MinesweeperApp {
    public static void main(String[] args) {
        GameRunner runner = new GameRunner(MinePlacerFactory.randomFactory());
        runner.run(System.in, System.out);
    }
}
