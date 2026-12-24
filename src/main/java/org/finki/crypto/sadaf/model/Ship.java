package org.finki.crypto.sadaf.model;

import java.util.ArrayList;
import java.util.List;

public record Ship(int row, int col, int length, Orientation orientation) {

    /** The cells covered by this ship. Throws if any of them is outside the board. */
    public List<Coordinate> cells() {
        List<Coordinate> cells = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            cells.add(orientation == Orientation.HORIZONTAL
                    ? new Coordinate(row, col + i)
                    : new Coordinate(row + i, col));
        }
        return cells;
    }
}
