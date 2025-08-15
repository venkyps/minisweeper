package com.example.minesweeper;

import java.util.Random;

/** Strategy for placing mines on a board. */
public interface MinePlacer {
    void placeMines(Board board, int mineCount);

    /** Default random placer with an internal Random. */
    static MinePlacer random() {
        return new RandomMinePlacer(new Random());
    }

    /** Random placer with a given seed, helpful for demos or reproducible runs. */
    static MinePlacer randomWithSeed(long seed) {
        return new RandomMinePlacer(new Random(seed));
    }
}

class RandomMinePlacer implements MinePlacer {
    private final Random random;

    RandomMinePlacer(Random random) {
        this.random = random;
    }

    @Override
    public void placeMines(Board board, int mineCount) {
        int size = board.size();
        int total = size * size;
        if (mineCount < 0 || mineCount > total) {
            throw new IllegalArgumentException("Invalid mine count: " + mineCount);
        }
        int placed = 0;
        while (placed < mineCount) {
            int idx = random.nextInt(total);
            int r = idx / size;
            int c = idx % size;
            if (!board.cell(r, c).isMine()) {
                board.cell(r, c).setMine(true);
                placed++;
            }
        }
    }
}
