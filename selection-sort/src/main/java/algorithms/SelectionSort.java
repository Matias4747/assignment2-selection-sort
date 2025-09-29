package algorithms;

import metrics.PerformanceTracker;

public class SelectionSort {

    /**
     * Сортировка выбором с:
     *  - сбором метрик (сравнения, свапы, чтения/записи),
     *  - ранним выходом (если оставшаяся часть уже неубывающая и минимум на месте).
     */
    public static void sort(int[] a, PerformanceTracker m) {
        if (a == null) throw new IllegalArgumentException("Input array cannot be null");
        if (m == null) m = new PerformanceTracker();

        int n = a.length;
        if (n < 2) return;

        m.start();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            boolean noInversionsInPass = true; // признак "хвост уже монотонно неубывает"

            for (int j = i + 1; j < n; j++) {
                // сравнение для выбора минимума
                m.compare();
                m.read(2); // a[j], a[minIndex]
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }

                // параллельно проверяем наличие инверсий в хвосте
                if (j > i + 1) {
                    m.compare();
                    m.read(2); // a[j], a[j-1]
                    if (a[j] < a[j - 1]) {
                        noInversionsInPass = false;
                    }
                }
            }

            if (minIndex != i) {
                // swap a[i] <-> a[minIndex]
                m.read(2);
                int tmp = a[i];
                a[i] = a[minIndex];
                m.write(1);
                a[minIndex] = tmp;
                m.write(1);
                m.swap();
            } else if (noInversionsInPass) {
                // минимум на месте и хвост без инверсий => уже отсортировано
                break;
            }
        }

        m.stop();
    }
}
