package org.finki.crypto.sadaf.model;

/** A cell of the 10x10 board. Out-of-bounds coordinates cannot be constructed. */
public record Coordinate(int row, int col) {
    public static final int SIZE = 10;

    public Coordinate {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            throw new IllegalArgumentException("Out of bounds: row and column must be between 0 and " + (SIZE - 1));
        }
    }

    /** Position in the row-by-row list of 100 cells. */
    public int index() {
        return row * SIZE + col;
    }

    @Override
    public String toString() {
        return "(" + row + "," + col + ")";
    }
}
