package org.finki.crypto.sadaf;

import org.finki.crypto.sadaf.crypto.BoardOwner;
import org.finki.crypto.sadaf.game.Game;
import org.finki.crypto.sadaf.model.Coordinate;
import org.finki.crypto.sadaf.model.Fleet;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    // Small keys keep the tests fast; the game itself uses 2048 bits.
    private static final int TEST_BITS = 1024;

    private static Game newGame() {
        return new Game(new BoardOwner(TestFleets.fleet(), TEST_BITS), new BoardOwner(TestFleets.fleet(), TEST_BITS));
    }

    private static List<Coordinate> cells(boolean occupied) {
        Fleet fleet = TestFleets.fleet();
        List<Coordinate> result = new ArrayList<>();
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Coordinate c = new Coordinate(row, col);
                if (fleet.occupies(c) == occupied) {
                    result.add(c);
                }
            }
        }
        return result;
    }

    @Test
    void reportsHitAndMissAndAlternatesTurns() {
        Game game = newGame();
        assertEquals(0, game.currentPlayer());
        assertEquals(Game.Result.HIT, game.fire(0, 0));
        assertEquals(1, game.currentPlayer());
        assertEquals(Game.Result.MISS, game.fire(9, 9));
        assertEquals(0, game.currentPlayer());
        assertEquals(1, game.hits(0).size());
        assertEquals(1, game.misses(1).size());
    }

    @Test
    void repeatedGuessIsRejectedWithoutConsumingTheTurn() {
        Game game = newGame();
        game.fire(0, 0);
        game.fire(9, 9);
        assertThrows(IllegalArgumentException.class, () -> game.fire(0, 0));
        assertEquals(0, game.currentPlayer());
        assertEquals(1, game.hits(0).size());
        // the same cell is still available to the other player
        game.fire(0, 1);
        assertDoesNotThrow(() -> game.fire(0, 0));
    }

    @Test
    void outOfBoundsGuessIsRejectedWithoutConsumingTheTurn() {
        Game game = newGame();
        for (int[] bad : new int[][]{{-1, 0}, {0, -1}, {10, 0}, {0, 10}}) {
            assertThrows(IllegalArgumentException.class, () -> game.fire(bad[0], bad[1]));
        }
        assertEquals(0, game.currentPlayer());
        assertTrue(game.misses(0).isEmpty());
    }

    @Test
    void winnerIsDeclaredExactlyOnTheSixteenthUniqueHit() {
        Game game = newGame();
        List<Coordinate> ships = cells(true);
        List<Coordinate> water = cells(false);
        for (int i = 0; i < 15; i++) {
            game.fire(ships.get(i).row(), ships.get(i).col());
            game.fire(water.get(i).row(), water.get(i).col());
        }
        assertTrue(game.winner().isEmpty());
        game.fire(ships.get(15).row(), ships.get(15).col());
        assertEquals(0, game.winner().orElseThrow());
        assertEquals(16, game.hits(0).size());
        assertThrows(IllegalStateException.class, () -> game.fire(9, 9));
    }
}
