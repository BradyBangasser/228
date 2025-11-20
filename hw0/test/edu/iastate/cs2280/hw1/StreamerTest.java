package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.State;
import edu.iastate.cs2280.hw1.Streamer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Brady Bangasser
 * This class tests methods defined in the Streamer class
 */
public class StreamerTest {
    @Test
    @DisplayName("Who Test")
    void testWho() {
        Streamer streamer = new Streamer(null, 0, 0);
        assertEquals(State.STREAMER, streamer.who());
    }

    @Test
    @DisplayName("Who Test")
    void testNext() {
        assertEquals(State.STREAMER,  new Streamer(null, 0, 0).who());
    }

    @Test
    @DisplayName("Get Char Test")
    void testGetChar() {
        assertEquals('S',  new Streamer(null, 0, 0).getChar());
    }
}
