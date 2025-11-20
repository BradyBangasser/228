package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.Empty;
import edu.iastate.cs2280.hw1.State;
import edu.iastate.cs2280.hw1.Streamer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
/**
 * @author Brady Bangasser
 * This class tests methods defined in the Empty class
 */
public class EmptyTest {
    @Test
    @DisplayName("Who Test")
    void testWho() {
        Empty empty = new Empty(null, 0, 0);
        assertEquals(State.EMPTY, empty.who());
    }

    @Test
    @DisplayName("Who Test")
    void testNext() {
        assertEquals(State.EMPTY,  new Empty(null, 0, 0).who());
    }

    @Test
    @DisplayName("Get Char Test")
    void testGetChar() {
        assertEquals('E',  new Empty(null, 0, 0).getChar());
    }
}
