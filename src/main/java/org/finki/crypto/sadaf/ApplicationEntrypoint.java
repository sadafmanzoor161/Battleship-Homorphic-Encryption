package org.finki.crypto.sadaf;

import org.finki.crypto.sadaf.crypto.BoardOwner;
import org.finki.crypto.sadaf.game.ConsoleGame;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class ApplicationEntrypoint {
    // Without the native GMP library (e.g. on Windows) Javallier warns on every operation; hide that noise.
    private static final Logger LIBRARY_LOG = Logger.getLogger("com.n1analytics.paillier");

    public static void main(String[] args) {
        LIBRARY_LOG.setLevel(Level.OFF);
        new ConsoleGame(new Scanner(System.in), System.out, BoardOwner.KEY_BITS).run();
    }
}
