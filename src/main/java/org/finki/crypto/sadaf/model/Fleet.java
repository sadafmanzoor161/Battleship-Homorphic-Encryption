package org.finki.crypto.sadaf.model;

import java.util.*;

/** A validated fleet: exactly five ships of 5, 4, 3, 2 and 2 cells. Touching is allowed, overlap is not. */
public final class Fleet {
    public static final List<Integer> SHIP_LENGTHS = List.of(5, 4, 3, 2, 2);
    public static final int OCCUPIED_CELLS = 16;

    private final Set<Coordinate> occupied = new HashSet<>();

    public Fleet(List<Ship> ships) {
        List<Integer> lengths = ships.stream().map(Ship::length).sorted(Comparator.reverseOrder()).toList();
        if (!lengths.equals(SHIP_LENGTHS)) {
            throw new IllegalArgumentException("A fleet needs exactly five ships of lengths " + SHIP_LENGTHS);
        }
        for (Ship ship : ships) {
            for (Coordinate cell : ship.cells()) {
                if (!occupied.add(cell)) {
                    throw new IllegalArgumentException("Ships must not overlap (cell " + cell + ")");
                }
            }
        }
    }

    public static Fleet random(Random random) {
        List<Ship> ships = new ArrayList<>();
        Set<Coordinate> taken = new HashSet<>();
        for (int length : SHIP_LENGTHS) {
            while (true) {
                Orientation o = random.nextBoolean() ? Orientation.HORIZONTAL : Orientation.VERTICAL;
                int row = random.nextInt(o == Orientation.VERTICAL ? Coordinate.SIZE - length + 1 : Coordinate.SIZE);
                int col = random.nextInt(o == Orientation.HORIZONTAL ? Coordinate.SIZE - length + 1 : Coordinate.SIZE);
                Ship ship = new Ship(row, col, length, o);
                if (Collections.disjoint(taken, ship.cells())) {
                    taken.addAll(ship.cells());
                    ships.add(ship);
                    break;
                }
            }
        }
        return new Fleet(ships);
    }

    public boolean occupies(Coordinate cell) {
        return occupied.contains(cell);
    }

    /** For the owner's own screen only. Never write this to a shared log. */
    public String render() {
        StringBuilder sb = new StringBuilder("  0 1 2 3 4 5 6 7 8 9\n");
        for (int row = 0; row < Coordinate.SIZE; row++) {
            sb.append(row);
            for (int col = 0; col < Coordinate.SIZE; col++) {
                sb.append(' ').append(occupies(new Coordinate(row, col)) ? 'O' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Fleet[hidden]";
    }
}
