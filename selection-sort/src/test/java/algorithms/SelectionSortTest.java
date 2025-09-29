package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SelectionSortTest {

    @Test
    void emptyArray() {
        int[] a = {};
        SelectionSort.sort(a, new PerformanceTracker());
        assertArrayEquals(new int[]{}, a);
    }

    @Test
    void singleElement() {
        int[] a = {7};
        SelectionSort.sort(a, new PerformanceTracker());
        assertArrayEquals(new int[]{7}, a);
    }

    @Test
    void duplicates() {
        int[] a = {5, 1, 5, 1, 5, 1};
        int[] expected = a.clone();
        Arrays.sort(expected);
        SelectionSort.sort(a, new PerformanceTracker());
        assertArrayEquals(expected, a);
    }

    @Test
    void alreadySorted() {
        int[] a = {1, 2, 3, 4, 5};
        int[] expected = a.clone();
        SelectionSort.sort(a, new PerformanceTracker());
        assertArrayEquals(expected, a);
    }

    @Test
    void reversed() {
        int[] a = {5, 4, 3, 2, 1};
        int[] expected = a.clone();
        Arrays.sort(expected);
        SelectionSort.sort(a, new PerformanceTracker());
        assertArrayEquals(expected, a);
    }

    @Test
    void randomMany() {
        Random rnd = new Random(123);
        for (int t = 0; t < 20; t++) {
            int n = 100 + rnd.nextInt(200);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(1000);
            int[] expected = a.clone();
            Arrays.sort(expected);
            SelectionSort.sort(a, new PerformanceTracker());
            assertArrayEquals(expected, a);
        }
    }
}
