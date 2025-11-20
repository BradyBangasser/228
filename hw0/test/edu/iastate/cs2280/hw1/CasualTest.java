package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.Casual;
import edu.iastate.cs2280.hw1.State;
import edu.iastate.cs2280.hw1.Streamer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Brady Bangasser
 * This class tests methods defined in the Casual class
 */
public class CasualTest {
    @Test
    @DisplayName("Who Test")
    void testWho() {
        Casual casual = new Casual(null, 0, 0);
        assertEquals(State.CASUAL, casual.who());
    }

    @Test
    @DisplayName("Who Test")
    void testNext() {
        assertEquals(State.CASUAL,  new Casual(null, 0, 0).who());
    }

    @Test
    @DisplayName("Get Char Test")
    void testGetChar() {
        assertEquals('C',  new Casual(null, 0, 0).getChar());
    }
}
