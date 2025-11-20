package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.Reseller;
import edu.iastate.cs2280.hw1.State;
import edu.iastate.cs2280.hw1.Streamer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResellerTest {
    @Test
    @DisplayName("Who Test")
    void testWho() {
        Reseller reseller = new Reseller(null, 0, 0);
        assertEquals(State.RESELLER, reseller.who());
    }

    @Test
    @DisplayName("Who Test")
    void testNext() {
        assertEquals(State.RESELLER,  new Reseller(null, 0, 0).who());
    }

    @Test
    @DisplayName("Get Char Test")
    void testGetChar() {
        assertEquals('R',  new Reseller(null, 0, 0).getChar());
    }
}
