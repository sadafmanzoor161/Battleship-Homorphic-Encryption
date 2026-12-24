package org.finki.crypto.sadaf;

import org.finki.crypto.sadaf.crypto.BoardOwner;
import org.finki.crypto.sadaf.crypto.Evaluator;
import org.finki.crypto.sadaf.model.Coordinate;
import org.finki.crypto.sadaf.model.Fleet;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class CryptoTest {

    @Test
    void encryptedResultMatchesPlaintextForEveryCell() {
        Fleet fleet = Fleet.random(new Random(42));
        BoardOwner owner = new BoardOwner(fleet, 1024);
        Evaluator evaluator = owner.createEvaluator();
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Coordinate c = new Coordinate(row, col);
                assertEquals(fleet.occupies(c), owner.isHit(evaluator.evaluate(c)), "cell " + c);
            }
        }
    }

    @Test
    void worksWithProductionKeySize() {
        BoardOwner owner = new BoardOwner(TestFleets.fleet());
        Evaluator evaluator = owner.createEvaluator();
        assertTrue(owner.isHit(evaluator.evaluate(new Coordinate(0, 0))));
        assertFalse(owner.isHit(evaluator.evaluate(new Coordinate(9, 9))));
    }
}
