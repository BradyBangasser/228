package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.Casual;
import edu.iastate.cs2280.hw1.State;
import edu.iastate.cs2280.hw1.Town;
import edu.iastate.cs2280.hw1.TownCell;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Brady Bangasser
 * This class tests methods defined in the Town class
 */
public class TownTest {
    @Test
    @DisplayName("Bad File Input")
    void badFileInputTest() {
        try {
            // cryptographically secure pseudo random string, tester shouldn't have this file on their system
            new Town("609df2fbd95df0845bc419ec410f7a861a88186443214527cb78ff1fb285c48b");
        } catch (FileNotFoundException err) {
            return; // Test passed
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    @DisplayName("Valid Test Input")
    void goodFileInputTest() {
        Town town = null;
        try {
            // cryptographically secure pseudo random string, tester shouldn't have this file on their system
            town = new Town("ISP4x4.txt");
        } catch (FileNotFoundException err) {
            System.out.println("Failed to open ISP4x4.txt, ensure it is in the current directory");
            fail();
        } catch (Exception e) {
            fail();
        }

        assertEquals("O R O R\nE E C O\nE S O S\nE O R R\n", town.toString());
    }

    @ParameterizedTest(name = "width: {0}x{1}")
    @CsvSource({
            "5,5",
            "40, 67",
            "50,92"
    })
    void testWidth(int len, int wid) {
        assertEquals(wid, new Town(len, wid).getWidth());
    }

    @ParameterizedTest(name = "height: {0}x{1}")
    @CsvSource({
            "5,5",
            "40, 67",
            "50,92"
    })
    void testLen(int len, int wid) {
        assertEquals(len, new Town(len, wid).getLength());
    }

    @Test
    @DisplayName("Random Init Test")
    void testRandomInit() {
        Town town = new Town(4, 4);
        town.randomInit(10);

        assertEquals("O R O R \nE E C O \nE S O S \nE O R R \n", town.toString());
    }

    @Test
    @DisplayName("Next Test")
    void nextTest() {
        Town town = new Town(4, 4);
        town.randomInit(10);

        town = town.next();
        assertEquals("E E E E \nC C O E \nC O E O \nC E E E \n", town.toString());

        town = town.next();
        assertEquals("R C C C \nC C E C \nC E C E \nC C C C \n", town.toString());
    }

    @ParameterizedTest(name = "Get Cell Neighbor Test, seed {0}")
    @CsvSource({
        "10",
        "40",
        "890",
        "68",
    })
    // This test can be improved
    void getCellNeighborTest(int seed) {
        Town town = new Town(3, 3);
        town.randomInit(seed);

        assertArrayEquals(new TownCell[]{ town.grid[0][1], town.grid[1][0], town.grid[1][1] }, town.getCellNeighbors(town.grid[0][0]));
        assertArrayEquals(new TownCell[]{ town.grid[0][0], town.grid[0][1], town.grid[0][2],town.grid[1][0], town.grid[1][2], town.grid[2][0], town.grid[2][1], town.grid[2][2] }, town.getCellNeighbors(town.grid[1][1]));
        assertArrayEquals(new TownCell[]{ town.grid[1][1], town.grid[1][2], town.grid[2][1] }, town.getCellNeighbors(town.grid[2][2]));
    }

    @Test
    @DisplayName("ToString Test")
    void toStringTest() {
        Town town = null;
        try {
            town = new Town("ISP4x4.txt");
        } catch (FileNotFoundException err) {
            System.out.println("Test file not found, ensure that the Valid File Input test passed and the ISP4x4 file is in your current directory");
            fail();
        } catch (Exception err) {
            fail(err.getMessage());
        }

        assertEquals("O R O R\nE E C O\nE S O S\nE O R R\n", town.toString());
    }
}
