package org.finki.crypto.sadaf.crypto;

import com.n1analytics.paillier.EncryptedNumber;
import com.n1analytics.paillier.PaillierPrivateKey;
import org.finki.crypto.sadaf.model.Coordinate;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class RerandomizationTest {
    @Test
    void answerCannotBeMatchedToTheStoredCell() {
        PaillierPrivateKey key = PaillierPrivateKey.create(1024);
        EncryptedNumber cell = key.getPublicKey().createSignedContext()
                .encrypt(1L).getSafeEncryptedNumber();
        Evaluator evaluator = new Evaluator(Collections.nCopies(100, cell));

        EncryptedNumber answer = evaluator.evaluate(new Coordinate(0, 0));

        assertEquals(BigInteger.ONE, answer.decrypt(key).decodeBigInteger());
        assertNotEquals(cell.calculateCiphertext(), answer.calculateCiphertext());
    }
}
