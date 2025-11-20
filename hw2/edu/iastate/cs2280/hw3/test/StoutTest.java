package edu.iastate.cs2280.hw3.test;

import edu.iastate.cs2280.hw3.StoutList;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StoutTest {

    @RepeatedTest(10000)
    void test_iterator() {
        Random rand = new Random();
        StoutList<Integer> list = new StoutList<>();
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList<Integer> outList = new ArrayList<>();

        int length = rand.nextInt(500000);
        System.out.printf("Testing iterator with array %d elements\n", length);

        for (int i = 0; i < length; i++) {
            int add = rand.nextInt(5000000);
            list.add(add);
            arrayList.add(add);
        }

        var iter = list.iterator();

        while (iter.hasNext()) {
            outList.add(iter.next());
        }

        assertArrayEquals(arrayList.toArray(), outList.toArray());
    }

    @RepeatedTest(5000)
    void test_iter_pos_constructor() {
        Random rand = new Random();
        int length = rand.nextInt(5000000);
        StoutList<Integer> list = new StoutList<>();
        ArrayList<Integer> arrayList = new ArrayList<>();

        System.out.printf("Testing iterator with array %d elements\n", length);

        for (int i = 0; i < length; i++) {
            int add = rand.nextInt(5000000);
            list.add(add);
            arrayList.add(add);
        }

        for (int i = 0; i < rand.nextInt(); i++) {
            int idx = rand.nextInt(length - 1);

            var li = list.iterator(idx);
            assertEquals(li.next(), arrayList.get(idx));
        }
    }

    @RepeatedTest(100000)
    void test_list_iterator_next() {
        Random rand = new Random();
        StoutList<Integer> list = new StoutList<>();
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList<Integer> outList = new ArrayList<>();

        int length = rand.nextInt(50000);
        System.out.printf("Testing iterator with array %d elements\n", length);

        for (int i = 0; i < length; i++) {
            int add = rand.nextInt(5000000);
            list.add(add);
            arrayList.add(add);
        }

        var iter = list.listIterator();

        while (iter.hasNext()) {
            outList.add(iter.next());
        }

        assertArrayEquals(arrayList.toArray(), outList.toArray());
    }

    @RepeatedTest(100000)
    void test_list_iterator_prev() {
        Random rand = new Random();
        StoutList<Integer> list = new StoutList<>();
        ArrayList<Integer> arrayList = new ArrayList<>();
        Stack<Integer> outList = new Stack<>();

        int length = rand.nextInt(900000);
        System.out.printf("Testing iterator with array %d elements\n", length);

        for (int i = 0; i < length; i++) {
            int add = rand.nextInt(5000000);
            list.add(add);
            arrayList.add(add);
        }

        var iter = list.listIterator(length);

        while (iter.hasPrevious()) {
            outList.push(iter.previous());
        }

        assertArrayEquals(arrayList.toArray(), list.toArray());
    }

    @Test
    void test_add() {
        StoutList<Character> list = new StoutList<>();
        list.add('A');
        list.add('B');
        list.add('X');
        list.add('X');
        list.add('C');
        list.add('D');
        list.add('E');

        list.remove(2);
        list.remove(2);

        System.out.println(list.toStringInternal());
        list.add('V');
        System.out.println(list.toStringInternal());
        list.add('W');
        System.out.println(list.toStringInternal());
//        list.add('W');
//        System.out.println(list.toStringInternal());
//        list.add(2, 'X');
//        System.out.println(list.toStringInternal());
//        list.add(2, 'Y');
//        System.out.println(list.toStringInternal());
//        list.add(2, 'Z');
//        System.out.println(list.toStringInternal());
//        // list.remove('W');
//        System.out.println(list.toStringInternal());
    }
}
