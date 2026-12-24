package org.finki.crypto.sadaf.crypto;

import com.n1analytics.paillier.EncryptedNumber;
import com.n1analytics.paillier.PaillierContext;
import com.n1analytics.paillier.PaillierPrivateKey;
import org.finki.crypto.sadaf.model.Coordinate;
import org.finki.crypto.sadaf.model.Fleet;

import java.util.ArrayList;
import java.util.List;

/** One player's private side: the plaintext fleet and the Paillier private key. Neither is ever handed out. */
public final class BoardOwner {
    public static final int KEY_BITS = 2048;

    private final Fleet fleet;
    private final PaillierPrivateKey privateKey;

    public BoardOwner(Fleet fleet) {
        this(fleet, KEY_BITS);
    }

    public BoardOwner(Fleet fleet, int keyBits) {
        this.fleet = fleet;
        this.privateKey = PaillierPrivateKey.create(keyBits);
    }

    /** Encrypts all 100 cells (1 = ship, 0 = water) and gives the evaluator only public material. */
    public Evaluator createEvaluator() {
        PaillierContext context = privateKey.getPublicKey().createSignedContext();
        List<EncryptedNumber> cells = new ArrayList<>();
        for (int row = 0; row < Coordinate.SIZE; row++) {
            for (int col = 0; col < Coordinate.SIZE; col++) {
                long value = fleet.occupies(new Coordinate(row, col)) ? 1 : 0;
                cells.add(context.encrypt(value).getSafeEncryptedNumber());
            }
        }
        return new Evaluator(cells);
    }

    /** Decrypts the evaluator's answer for one cell: 1 is a hit, 0 is a miss. */
    public boolean isHit(EncryptedNumber response) {
        return response.decrypt(privateKey).decodeBigInteger().signum() != 0;
    }
}
