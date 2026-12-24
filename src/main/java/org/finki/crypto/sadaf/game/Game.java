package org.finki.crypto.sadaf.game;

import com.n1analytics.paillier.EncryptedNumber;
import org.finki.crypto.sadaf.crypto.BoardOwner;
import org.finki.crypto.sadaf.crypto.Evaluator;
import org.finki.crypto.sadaf.model.Coordinate;
import org.finki.crypto.sadaf.model.Fleet;

import java.util.*;

/** Turn order, the public record of hits and misses, and the winner. Holds no plaintext boards. */
public final class Game {
    public enum Result { HIT, MISS }

    private final List<BoardOwner> owners;
    private final List<Evaluator> evaluators;
    private final List<Set<Coordinate>> hits = List.of(new LinkedHashSet<>(), new LinkedHashSet<>());
    private final List<Set<Coordinate>> misses = List.of(new LinkedHashSet<>(), new LinkedHashSet<>());
    private int turn = 0;
    private Integer winner;

    public Game(BoardOwner first, BoardOwner second) {
        this.owners = List.of(first, second);
        this.evaluators = List.of(first.createEvaluator(), second.createEvaluator());
    }

    /**
     * The current player fires at the opponent. An invalid or repeated guess throws
     * IllegalArgumentException and does not consume the turn.
     */
    public Result fire(int row, int col) {
        if (winner != null) {
            throw new IllegalStateException("The game is over");
        }
        Coordinate guess = new Coordinate(row, col);
        if (hits.get(turn).contains(guess) || misses.get(turn).contains(guess)) {
            throw new IllegalArgumentException("You already guessed " + guess);
        }
        int defender = 1 - turn;
        EncryptedNumber response = evaluators.get(defender).evaluate(guess);
        Result result = owners.get(defender).isHit(response) ? Result.HIT : Result.MISS;
        (result == Result.HIT ? hits : misses).get(turn).add(guess);

        if (hits.get(turn).size() == Fleet.OCCUPIED_CELLS) {
            winner = turn;
        } else {
            turn = defender;
        }
        return result;
    }

    public int currentPlayer() {
        return turn;
    }

    public OptionalInt winner() {
        return winner == null ? OptionalInt.empty() : OptionalInt.of(winner);
    }

    public Set<Coordinate> hits(int player) {
        return Collections.unmodifiableSet(hits.get(player));
    }

    public Set<Coordinate> misses(int player) {
        return Collections.unmodifiableSet(misses.get(player));
    }
}
