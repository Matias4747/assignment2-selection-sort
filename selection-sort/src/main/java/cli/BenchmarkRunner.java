package cli;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {

    private static int[] genArray(int n, String dist, Random rnd) {
        int[] a = new int[n];
        switch (dist) {
            case "sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                break;
            case "reversed":
                for (int i = 0; i < n; i++) a[i] = n - i;
                break;
            case "nearly":
                for (int i = 0; i < n; i++) a[i] = i;
                // сделаем немного обменов
                for (int k = 0; k < Math.max(1, n / 100); k++) {
                    int i = rnd.nextInt(n), j = rnd.nextInt(n);
                    int t = a[i]; a[i] = a[j]; a[j] = t;
                }
                break;
            default: // random
                for (int i = 0; i < n; i++) a[i] = rnd.nextInt(n * 10 + 1);
        }
        return a;
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000}; // хватит для стартовых прогонов
        String[] dists = {"random", "sorted", "reversed", "nearly"};
        Random rnd = new Random(42);

        System.out.println(PerformanceTracker.csvHeader());
        for (int n : sizes) {
            for (String dist : dists) {
                int[] arr = genArray(n, dist, rnd);
                PerformanceTracker m = new PerformanceTracker();
                SelectionSort.sort(arr, m);

                // sanity-check
                int[] copy = Arrays.copyOf(arr, arr.length);
                Arrays.sort(copy);
                if (!Arrays.equals(arr, copy)) {
                    throw new AssertionError("SelectionSort failed for n=" + n + ", dist=" + dist);
                }

                System.out.println(m.toCsvRow("selection-sort", n, dist));
            }
        }
    }
}
