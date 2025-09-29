package metrics;

public class PerformanceTracker {
    public long comparisons = 0;
    public long swaps = 0;
    public long arrayReads = 0;
    public long arrayWrites = 0;

    private long startNs = 0;
    private long endNs = 0;

    public void reset() {
        comparisons = swaps = arrayReads = arrayWrites = 0;
        startNs = endNs = 0;
    }

    public void compare() { comparisons++; }
    public void swap() { swaps++; }
    public void read(int count) { arrayReads += count; }
    public void write(int count) { arrayWrites += count; }

    public void start() { startNs = System.nanoTime(); }
    public void stop() { endNs = System.nanoTime(); }
    public double elapsedMillis() { return (endNs - startNs) / 1_000_000.0; }

    public static String csvHeader() {
        return "algo,n,dist,time_ms,comparisons,swaps,reads,writes";
    }
    public String toCsvRow(String algo, int n, String dist) {
        return String.format("%s,%d,%s,%.3f,%d,%d,%d,%d",
                algo, n, dist, elapsedMillis(), comparisons, swaps, arrayReads, arrayWrites);
    }
}
