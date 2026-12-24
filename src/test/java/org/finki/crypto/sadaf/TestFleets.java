package org.finki.crypto.sadaf;

import org.finki.crypto.sadaf.model.*;

import java.util.List;

/** Fixed fleet used by the tests: each ship starts in column 0 of rows 0 to 4. */
public final class TestFleets {
    public static List<Ship> ships() {
        return List.of(ship(0, 0, 5), ship(1, 0, 4), ship(2, 0, 3), ship(3, 0, 2), ship(4, 0, 2));
    }

    public static Ship ship(int row, int col, int length) {
        return new Ship(row, col, length, Orientation.HORIZONTAL);
    }

    public static Fleet fleet() {
        return new Fleet(ships());
    }
}
