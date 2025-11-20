package edu.iastate.cs2280.hw2.test;

import edu.iastate.cs2280.hw2.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;

import static org.junit.jupiter.api.Assertions.*;

public class PointScannerTest {
    static final Point expected_points[] = {
            new Point(0, 0),
            new Point(-3, -9),
            new Point(0, -10),
            new Point(8, 4),
            new Point(3, 3),
            new Point(-6, 3),
            new Point(-2, 1),
            new Point(10, 5),
            new Point(-7, -10),
            new Point(5, -2),
            new Point(7, 3),
            new Point(10, 5),
            new Point(-7, -10),
            new Point(0, 8),
            new Point(-1, -6),
            new Point(-10, 0),
            new Point(5, 5),
    };

    static final Point mp = new Point(0, 1);

    @Test
    @DisplayName("File point input test")
    public void testInput() {
        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points2.txt", a);
                Point pts[] = ps.getPoints();
                assertArrayEquals(expected_points, pts);
                ps.scan();

                assertEquals(ps.toString(), ps.toString());
                System.out.println(ps.stats());
            }
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }

    @Test
    @DisplayName("File point invalid input test")
    public void testInvalidInput() {
        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points1.txt", a);
                fail("Point Scanner Constructor didn't fail");
            }
        } catch (InputMismatchException err) {
            return;
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }

    @Test
    @DisplayName("File point input test")
    public void testOtherValidInput() {
        Point pts[] = new Point[5];

        for (int i = 0; i < 5; i++) {
            pts[i] = new Point(i, i);
        }

        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points0.txt", a);
                ps.scan();

                assertArrayEquals(pts, ps.getPoints());
            }
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }

    @Test
    @DisplayName("Null Input Test")
    public void testNullInput() {
        Point pts[] = new Point[5];

        for (int i = 0; i < 5; i++) {
            pts[i] = new Point(i, i);
        }

        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner((Point[]) null, a);
                ps.scan();

                assertArrayEquals(pts, ps.getPoints());
            }
        } catch (IllegalArgumentException err) {
            return;
        }
    }

    @Test
    @DisplayName("Test Midpoint")
    public void testMidpoint() {
        Point mp = new Point(2, 2);

        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points0.txt", a);
                ps.scan();
                assertEquals("MCP: " + mp.toString(), ps.toString());
            }
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }

    @Test
    @DisplayName("Test Midpoint")
    public void testOtherMidpoint() {
        Point mp = new Point(0, 1);

        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points2.txt", a);
                ps.scan();
                assertEquals("MCP: " + mp.toString(), ps.toString());
            }
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }

    @Test
    @DisplayName("Test Output")
    public void testOutput() {
        Point mp = new Point(2, 2);

        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points0.txt", a);
                ps.scan();
                ps.writeMCPToFile("myfile.txt");
            }
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }

    @Test
    @DisplayName("Test Zero Input")
    public void testZeroOutput() {
        Point mp = new Point(2, 2);

        try {
            for (Algorithm a : Algorithm.values()) {
                PointScanner ps = new PointScanner("/home/bardy/Documents/code/2280/hw1/edu/iastate/cs2280/hw2/test/files/points3.txt", a);
            }
        } catch (IllegalArgumentException err) {
            return;
        } catch (Exception err) {
            fail(err.getMessage());
        }
    }
}
