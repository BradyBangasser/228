package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.Outage;
import edu.iastate.cs2280.hw1.State;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Brady Bangasser
 * This class tests methods defined in the Outage class
 */
public class OutageTest {
    @Test
    @DisplayName("Who Test")
    void testWho() {
        Outage outage = new Outage(null, 0, 0);
        assertEquals(State.OUTAGE, outage.who());
    }

    @Test
    @DisplayName("Who Test")
    void testNext() {
        assertEquals(State.OUTAGE,  new Outage(null, 0, 0).who());
    }

    @Test
    @DisplayName("Get Char Test")
    void testGetChar() {
        assertEquals('O',  new Outage(null, 0, 0).getChar());
    }
}
