package edu.iastate.cs2280.hw1;

import edu.iastate.cs2280.hw1.ISPBusiness;
import edu.iastate.cs2280.hw1.Town;
import edu.iastate.cs2280.hw1.TownCell;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Brady Bangasser
 * This class tests methods defined in the ISPBusiness class
 */
public class ISPBusinessTest {
    @Test
    @DisplayName("Get Profit")
    void testGetProfit() {
        Town town;
        town = new Town(4, 4);
        town.randomInit(10);
        assertEquals(1, ISPBusiness.getProfit(town));
        town = new Town(2, 2);
        town.randomInit(75);
        assertEquals(2, ISPBusiness.getProfit(town));
        town = new Town(10, 10);
        town.randomInit(2354);
        assertEquals(15, ISPBusiness.getProfit(town));
    }

    @ParameterizedTest(name = "{0}x{1}, seed: {2}, ({3}, {4}), {5}")
    @CsvSource({
            "2, 2, 40, 0, 0, R",
            "4, 4, 10, 3, 3, E",
            "5, 5, 72, 2, 4, E",
            "1, 1, 98, 0, 0, R", // I just wanted to see what it would do, rule 6A converts it into a reseller
            "4, 2, 1, 1, 0, O",
    })
    void testNext(int rows, int columns, int seed, int row, int col, String expected) {
        Town town = new Town(rows, columns);
        town.randomInit(seed);
        TownCell next = ISPBusiness.next(town, town.grid[row][col]);
        assertEquals(expected.charAt(0), next.getChar());
    }

    @Nested
    class MainTest {
        private ByteArrayInputStream in;
        private ByteArrayOutputStream out;
        @BeforeEach
        void setupPuts() {
            out = new ByteArrayOutputStream();
            System.setOut(new PrintStream(out));
        }

        private void input(String sin) {
            in = new ByteArrayInputStream(sin.getBytes());
            System.setIn(in);
        }

        private String output() {
            return out.toString();
        }

        @AfterEach
        void setSystemPut() {
            System.setIn(System.in);
            System.setOut(System.out);
        }

        @Test
        @DisplayName("Main Bad Selection Test")
        void testMainInvalidNumber() {
            input("3");
            try {
                ISPBusiness.main(new String[0]);
                // This catch is just because of an issue with the IO streams
            } catch (NoSuchElementException err) {}

            assertEquals("How to populate grid (type 1 or 2): 1: from a file. 2: randomly with seed\nHow to populate grid (type 1 or 2): 1: from a file. 2: randomly with seed\n", output());
        }

        @Test
        @DisplayName("Main File Selection Test")
        void testMainValidFileInput() {
            input("1\n");
            try {
                ISPBusiness.main(new String[0]);
                // This catch is just because of an issue with the IO streams
            } catch (NoSuchElementException err) {}

            assertEquals("How to populate grid (type 1 or 2): 1: from a file. 2: randomly with seed\nPlease enter file path:\n", output());
        }

        @Test
        @DisplayName("Main File Selection Test")
        void testMainValidRandomInput() {
            input("2\n");
            try {
                ISPBusiness.main(new String[0]);
                // This catch is just because of an issue with the IO streams
            } catch (NoSuchElementException err) {}

            assertEquals("How to populate grid (type 1 or 2): 1: from a file. 2: randomly with seed\nProvide rows, cols and seed integer separated by spaces: \n", output());
        }
    }
}
