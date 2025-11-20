package edu.iastate.cs2280.hw2.test;

import edu.iastate.cs2280.hw2.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SortTest {
    static final int bounds = 5000000;
    static final int iterations = 10;
    static final int len_bound = 100000;

    private static <I extends Comparable<I>> int countItemsInArray(I array[], I item) {
        int count = 0;

        for (I i : array) {
            if (i.compareTo(item) == 0) count++;
        }

        return count;
    }

    static Random rangen = new Random();
    @Test
    @DisplayName("SelectionSort Testing")
    void testSelectionSort() {
        int i;
        Point p[], n[];

        for (int iters = 0; iters < iterations; iters++) {
            int plen = rangen.nextInt(len_bound);
            p = new Point[plen];

            for (i = 0; i < p.length; i++) {
                p[i] = new Point(rangen.nextInt(bounds), rangen.nextInt(bounds));
            }

            n = p.clone();

            AbstractSorter ss = new SelectionSorter(p);
            ss.setComparator(0);
            ss.sort();

            ss.getPoints(p);

            i = 1;
            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getX() <= p[i].getX());
                i++;
            }

            ss.setComparator(1);
            ss.sort();
            ss.getPoints(p);

            i = 1;

            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getY() <= p[i].getY());
                i++;
            }

            System.out.printf("Test %d with %d elements passed!\n", iters, p.length);
        }
    }

    @Test
    @DisplayName("InsertionSort Testing")
    void testInsertionSort() {
        int i;
        Point p[], n[];

        for (int iters = 0; iters < iterations; iters++) {
            int plen = rangen.nextInt(len_bound);
            p = new Point[plen];

            for (i = 0; i < p.length; i++) {
                p[i] = new Point(rangen.nextInt(bounds), rangen.nextInt(bounds));
            }

            n = p.clone();

            AbstractSorter ss = new InsertionSorter(p);
            ss.setComparator(0);
            ss.sort();

            ss.getPoints(p);

            i = 1;
            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getX() <= p[i].getX());
                i++;
            }

            ss.setComparator(1);
            ss.sort();
            ss.getPoints(p);

            i = 1;

            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getY() <= p[i].getY());
                i++;
            }

            System.out.printf("Test %d with %d elements passed!\n", iters, p.length);
        }
    }

    @Test
    @DisplayName("QuickSort Testing")
    void testQuickSort() {
        int i;
        Point p[], n[];

        for (int iters = 0; iters < iterations; iters++) {
            int plen = rangen.nextInt(len_bound);
            p = new Point[plen];

            for (i = 0; i < p.length; i++) {
                p[i] = new Point(rangen.nextInt(bounds), rangen.nextInt(bounds));
            }

            n = p.clone();

            AbstractSorter ss = new QuickSorter(p);
            ss.setComparator(0);
            ss.sort();

            ss.getPoints(p);

            i = 1;
            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getX() <= p[i].getX());
                i++;
            }

            ss.setComparator(1);
            ss.sort();
            ss.getPoints(p);

            i = 1;

            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getY() <= p[i].getY());
                i++;
            }

            System.out.printf("Test %d with %d elements passed!\n", iters, p.length);
        }
    }

    @Test
    @DisplayName("MergeSort Testing")
    void testMergeSort() {
        int i;
        Point p[], n[];

        for (int iters = 0; iters < iterations; iters++) {
            int plen = rangen.nextInt(len_bound);
            p = new Point[plen];

            for (i = 0; i < p.length; i++) {
                p[i] = new Point(rangen.nextInt(bounds), rangen.nextInt(bounds));
            }

            n = p.clone();

            AbstractSorter ss = new MergeSorter(p);
            ss.setComparator(0);
            ss.sort();

            ss.getPoints(p);

            i = 1;
            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getX() <= p[i].getX());
                i++;
            }

            ss.setComparator(1);
            ss.sort();
            ss.getPoints(p);

            i = 1;

            while (i < p.length) {
                assert(SortTest.countItemsInArray(n, n[i]) == SortTest.countItemsInArray(p, n[i]));
                assert(p[i - 1].getY() <= p[i].getY());
                i++;
            }

            System.out.printf("Test %d with %d elements passed!\n", iters, p.length);
        }
    }
}
