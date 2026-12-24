package org.finki.crypto.sadaf;

import org.finki.crypto.sadaf.model.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.finki.crypto.sadaf.TestFleets.ship;
import static org.junit.jupiter.api.Assertions.*;

class FleetTest {

    private static List<Ship> withShip(int index, Ship replacement) {
        List<Ship> ships = new ArrayList<>(TestFleets.ships());
        ships.set(index, replacement);
        return ships;
    }

    private static void assertInvalid(List<Ship> ships) {
        assertThrows(IllegalArgumentException.class, () -> new Fleet(ships));
    }

    @Test
    void acceptsValidFleetWithTouchingAndVerticalShips() {
        assertDoesNotThrow(TestFleets::fleet);
        assertDoesNotThrow(() -> new Fleet(withShip(4, new Ship(8, 9, 2, Orientation.VERTICAL))));
    }

    @Test
    void rejectsWrongNumberOfShips() {
        assertInvalid(TestFleets.ships().subList(0, 4));
        List<Ship> six = new ArrayList<>(TestFleets.ships());
        six.add(ship(9, 0, 2));
        assertInvalid(six);
    }

    @Test
    void rejectsWrongLengths() {
        assertInvalid(withShip(0, ship(0, 0, 6)));
        assertInvalid(withShip(4, ship(4, 0, 3)));
        assertInvalid(withShip(4, ship(4, 0, 1)));
    }

    @Test
    void rejectsOverlap() {
        assertInvalid(withShip(4, ship(0, 0, 2)));
        assertInvalid(withShip(4, new Ship(0, 2, 2, Orientation.VERTICAL)));
    }

    @Test
    void rejectsShipsLeavingTheBoard() {
        assertInvalid(withShip(0, ship(0, 6, 5)));
        assertInvalid(withShip(4, new Ship(9, 9, 2, Orientation.VERTICAL)));
        assertInvalid(withShip(4, ship(-1, 0, 2)));
    }

    @Test
    void randomFleetsAlwaysOccupySixteenCells() {
        Random random = new Random(1);
        for (int i = 0; i < 500; i++) {
            Fleet fleet = Fleet.random(random);
            int cells = 0;
            for (int row = 0; row < 10; row++) {
                for (int col = 0; col < 10; col++) {
                    cells += fleet.occupies(new Coordinate(row, col)) ? 1 : 0;
                }
            }
            assertEquals(Fleet.OCCUPIED_CELLS, cells);
        }
    }
}
