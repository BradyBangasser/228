package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.Casual;
import edu.iastate.cs2280.hw1.State;
import edu.iastate.cs2280.hw1.Town;
import edu.iastate.cs2280.hw1.TownCell;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Brady Bangasser
 * This class tests methods defined in the TownCell class
 */
public class TownCellTest {
    @ParameterizedTest(name = "Constructor: ({0},{1})")
    @CsvSource({
            "5,5",
            "40, 67",
            "50,92"
    })
    void testConstructor(int r, int c) {
        // Calls super
        TownCell cell = new Casual(null, r, c);
        assertNotNull(cell);
    }

    @ParameterizedTest(name = "fromChar: {0} -> {1}")
    @CsvSource({
            "C,Casual",
            "S, Streamer",
            "O,Outage",
            "E,Empty",
            "R,Reseller"
    })
    void testFromChar(String c, String className) {
        assertEquals("class edu.iastate.cs2280.hw1." + className, TownCell.fromChar(null, 0, 0, c.charAt(0)).getClass().toString());
    }

    @Test
    @DisplayName("Census Test")
    void testCensus() {
        Town town = new Town(3, 3);
        town.randomInit(4);
        int census[] = new int[5];
        town.grid[0][0].census(census);
        assertArrayEquals(new int[]{ 0, 0, 2, 1, 0 }, census);
        town.grid[1][1].census(census);
        assertArrayEquals(new int[]{ 1, 2, 3, 2, 0 }, census);
        town.grid[2][2].census(census);
        assertArrayEquals(new int[]{ 1, 1, 1, 0, 0 }, census);
    }

    @ParameterizedTest(name = "fromChar: {0} -> {1}")
    @CsvSource({
            "2,Casual",
            "4, Streamer",
            "3,Outage",
            "1,Empty",
            "0,Reseller"
    })
    void testFromState(int s, String className) {
        assertEquals("class edu.iastate.cs2280.hw1." + className, TownCell.fromState(null, 0, 0, State.values()[s]).getClass().toString());
    }
}
