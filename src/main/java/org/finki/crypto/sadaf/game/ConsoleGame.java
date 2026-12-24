package org.finki.crypto.sadaf.game;

import org.finki.crypto.sadaf.crypto.BoardOwner;
import org.finki.crypto.sadaf.model.*;

import java.io.PrintStream;
import java.security.SecureRandom;
import java.util.*;

/** Two players sharing one console. Only guesses and HIT/MISS are printed during play. */
public final class ConsoleGame {
    private static final List<String> NAMES = List.of("Alice", "Bob");
    private static final String CLEAR = "\033[H\033[2J\033[3J";

    private final Scanner in;
    private final PrintStream out;
    private final int keyBits;

    public ConsoleGame(Scanner in, PrintStream out, int keyBits) {
        this.in = in;
        this.out = out;
        this.keyBits = keyBits;
    }

    public void run() {
        try {
            BoardOwner alice = setUp(NAMES.get(0));
            BoardOwner bob = setUp(NAMES.get(1));
            out.println("Encrypting both boards...");
            play(new Game(alice, bob));
        } catch (NoSuchElementException e) {
            out.println("\nInput closed, game abandoned.");
        }
    }

    private BoardOwner setUp(String name) {
        ask(name + ", make sure your opponent is not looking, then press Enter.");
        String mode = "";
        while (!mode.equals("r") && !mode.equals("m")) {
            mode = ask("Place ships [r]andomly or [m]anually? ").toLowerCase(Locale.ROOT);
        }
        Fleet fleet = mode.equals("r") ? Fleet.random(new SecureRandom()) : placeManually();
        if (ask("Show your board? [y/n] ").equalsIgnoreCase("y")) {
            out.println(fleet.render());
        }
        ask("Press Enter to hide the screen.");
        out.print(CLEAR);
        return new BoardOwner(fleet, keyBits);
    }

    private Fleet placeManually() {
        out.println("Enter each ship as: row col H|V (start cell; H goes right, V goes down).");
        List<Ship> ships = new ArrayList<>();
        Set<Coordinate> taken = new HashSet<>();
        for (int length : Fleet.SHIP_LENGTHS) {
            while (true) {
                String[] parts = ask("Ship of length " + length + ": ").split("\\s+");
                try {
                    if (parts.length != 3 || !parts[2].matches("[hHvV]")) {
                        throw new IllegalArgumentException("Type for example: 0 0 H");
                    }
                    Ship ship = new Ship(number(parts[0]), number(parts[1]), length,
                            parts[2].equalsIgnoreCase("h") ? Orientation.HORIZONTAL : Orientation.VERTICAL);
                    if (!Collections.disjoint(taken, ship.cells())) {
                        throw new IllegalArgumentException("Ships must not overlap");
                    }
                    taken.addAll(ship.cells());
                    ships.add(ship);
                    break;
                } catch (IllegalArgumentException e) {
                    out.println("Invalid: " + e.getMessage());
                }
            }
        }
        return new Fleet(ships);
    }

    private void play(Game game) {
        while (game.winner().isEmpty()) {
            int player = game.currentPlayer();
            String name = NAMES.get(player);
            String[] parts = ask(name + " (hits " + game.hits(player).size() + "/" + Fleet.OCCUPIED_CELLS
                    + ", misses " + game.misses(player).size() + "), enter row col: ").split("\\s+");
            try {
                if (parts.length != 2) {
                    throw new IllegalArgumentException("Type two numbers, for example: 3 7");
                }
                int row = number(parts[0]);
                int col = number(parts[1]);
                Game.Result result = game.fire(row, col);
                out.println(name + " fires at (" + row + "," + col + "): " + result);
            } catch (IllegalArgumentException e) {
                out.println("Rejected: " + e.getMessage() + ". Try again.");
            }
        }
        int winner = game.winner().getAsInt();
        out.println("GAME OVER. " + NAMES.get(winner) + " wins with " + game.hits(winner).size() + " hits.");
    }

    private static int number(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Not a whole number: " + text);
        }
    }

    private String ask(String prompt) {
        out.print(prompt);
        out.flush();
        return in.nextLine().trim();
    }
}
