package org.finki.crypto.sadaf;

import org.finki.crypto.sadaf.game.ConsoleGame;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleGameTest {

    private static String run(String input) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        new ConsoleGame(new Scanner(input), new PrintStream(bytes), 1024).run();
        return bytes.toString();
    }

    @Test
    void badInputIsRejectedAndTheSamePlayerTriesAgain() {
        String setUp = "\nr\nn\n\n";
        String output = run(setUp + setUp + "a b\n\n10 0\n1\n0 0\n");
        assertEquals(4, output.split("Rejected:", -1).length - 1);
        assertTrue(output.contains("Alice fires at (0,0): "));
        assertFalse(output.contains("Bob fires"));
    }

    @Test
    void manualPlacementRejectsInvalidShipsAndBoardsStayHidden() {
        String fleet = "0 0 H\n0 0 H\n0 8 H\nnonsense\n1 0 H\n2 0 H\n3 0 H\n4 0 H\n";
        String setUp = "\nm\n" + fleet + "n\n\n";
        String output = run(setUp + setUp);
        assertEquals(6, output.split("Invalid:", -1).length - 1);
        assertFalse(output.contains("0 1 2 3 4 5 6 7 8 9"));
    }
}
