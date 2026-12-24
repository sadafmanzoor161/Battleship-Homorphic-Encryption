package org.finki.crypto.sadaf.crypto;

import com.n1analytics.paillier.EncryptedNumber;
import org.finki.crypto.sadaf.model.Coordinate;

import java.util.List;

/** Holds one player's encrypted board. It has no private key and no plaintext board. */
public final class Evaluator {
    private final List<EncryptedNumber> encryptedCells;

    Evaluator(List<EncryptedNumber> encryptedCells) {
        this.encryptedCells = List.copyOf(encryptedCells);
    }

    /**
     * Weighted encrypted sum over all 100 cells: weight 1 for the guessed cell, 0 for every other one.
     * The result encrypts that cell's bit and is re-randomized, so it cannot be matched to a stored ciphertext.
     */
    public EncryptedNumber evaluate(Coordinate guess) {
        EncryptedNumber sum = encryptedCells.get(0).multiply(weight(0, guess));
        for (int i = 1; i < encryptedCells.size(); i++) {
            sum = sum.add(encryptedCells.get(i).multiply(weight(i, guess)));
        }
        return sum.obfuscate();
    }

    private static long weight(int index, Coordinate guess) {
        return index == guess.index() ? 1 : 0;
    }
}
