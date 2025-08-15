package com.example.minesweeper;

/** Factory to create a MinePlacer given runtime parameters (size and count). */
public interface MinePlacerFactory {
    MinePlacer create(int size, int mineCount);

    static MinePlacerFactory randomFactory() {
        return (size, mineCount) -> MinePlacer.random();
    }
}
