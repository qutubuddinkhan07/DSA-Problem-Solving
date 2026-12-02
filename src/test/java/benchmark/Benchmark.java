package benchmark;

import java.lang.management.ManagementFactory;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;

/*
 * Universal benchmark: compares the time and memory of any approaches
 * and estimates their Big-O from how the numbers grow as n grows.
 *
 * Usage (from a class with a main method in src/test/java):
 *
 *   Benchmark.of("LC 48 - Rotate Image", n -> Benchmark.randomMatrix(n))
 *           .sizes(250, 500, 1000, 2000)
 *           .approachVoid("bruteForce", sol::bruteForce)   // method returns void
 *           .approachVoid("optimal", sol::optimal)
 *           .run();
 *
 *   Benchmark.of("LC 1 - Two Sum", n -> Benchmark.randomArray(n))
 *           .approach("bruteForce", nums -> sol.bruteForce(nums, -1))   // method returns a value
 *           .approach("hashMap", nums -> sol.optimal(nums, -1))
 *           .run();
 *
 * Not a JUnit test on purpose: timing is unreliable on shared CI machines.
 */
public final class Benchmark<T> {

    private final String title;
    private final IntFunction<T> input;
    private final Map<String, Function<T, ?>> approaches = new LinkedHashMap<>();
    private int[] sizes = {1_000, 2_000, 4_000, 8_000};
    private int warmupRuns = 3;
    private int measuredRuns = 5;
    private long timeLimitMs = 2_000;

    // Results are mixed into this field so the JVM can't skip a call whose result is unused
    private static volatile int blackhole;

    private Benchmark(String title, IntFunction<T> input) {
        this.title = title;
        this.input = input;
    }

    /**
     * title: shown in the output. input: builds a NEW input of size n (called before every run).
     */
    public static <T> Benchmark<T> of(String title, IntFunction<T> input) {
        return new Benchmark<>(title, input);
    }

    /**
     * Input sizes to test. Doubling each time (500, 1000, 2000...) gives the clearest estimate.
     */
    public Benchmark<T> sizes(int... sizes) {
        this.sizes = sizes.clone();
        return this;
    }

    /**
     * Runs before measuring, to let the JVM compile the code. Default 3.
     */
    public Benchmark<T> warmup(int runs) {
        this.warmupRuns = runs;
        return this;
    }

    /**
     * Measured runs per size; the median is reported. Default 5.
     */
    public Benchmark<T> runs(int runs) {
        this.measuredRuns = runs;
        return this;
    }

    /**
     * If one run takes longer than this, bigger sizes are skipped for that approach. Default 2000 ms.
     */
    public Benchmark<T> timeLimitMs(long ms) {
        this.timeLimitMs = ms;
        return this;
    }

    /**
     * An approach that returns a value (int, boolean, List, int[] ...).
     */
    public Benchmark<T> approach(String name, Function<T, ?> fn) {
        approaches.put(name, fn);
        return this;
    }

    /**
     * An approach that returns nothing and changes its input (sorting, rotating ...).
     */
    public Benchmark<T> approachVoid(String name, Consumer<T> fn) {
        approaches.put(name, in -> {
            fn.accept(in);
            return in;
        });
        return this;
    }

    public void run() {
        System.out.println();
        System.out.println("=== " + title + " ===");
        System.out.printf("%-14s %9s %12s %12s %13s %10s %10s%n",
                "approach", "n", "median", "fastest", "memory", "time x", "memory x");

        List<String> summary = new ArrayList<>();
        for (Map.Entry<String, Function<T, ?>> e : approaches.entrySet()) {
            String name = e.getKey();
            Function<T, ?> fn = e.getValue();
            List<double[]> points = new ArrayList<>();   // {n, medianNs, bytes}
            String stoppedAt = null;

            for (int n : sizes) {
                long[] times = new long[measuredRuns];
                boolean tooSlow = false;

                for (int i = 0; i < warmupRuns + measuredRuns; i++) {
                    T in = input.apply(n);                // building the input is NOT timed
                    long start = System.nanoTime();
                    Object result = fn.apply(in);
                    long elapsed = System.nanoTime() - start;
                    consume(result);
                    if (i >= warmupRuns) times[i - warmupRuns] = elapsed;
                    if (elapsed / 1_000_000 > timeLimitMs) {
                        tooSlow = true;
                        break;
                    }
                }
                if (tooSlow) {
                    stoppedAt = "stopped at n = " + n + " (one run took over " + timeLimitMs + " ms)";
                    break;
                }

                T in = input.apply(n);
                long before = allocatedBytes();
                Object result = fn.apply(in);
                long bytes = before < 0 ? -1 : allocatedBytes() - before;
                consume(result);

                Arrays.sort(times);
                double median = times[times.length / 2];
                double fastest = times[0];

                String timeGrowth = "", memGrowth = "";
                if (!points.isEmpty()) {
                    double[] prev = points.get(points.size() - 1);
                    timeGrowth = String.format("%.1fx", median / Math.max(prev[1], 1));
                    memGrowth = (bytes < 0 || prev[2] < 1024) ? "-" : String.format("%.1fx", bytes / prev[2]);
                }
                points.add(new double[]{n, median, bytes});

                System.out.printf("%-14s %9d %12s %12s %13s %10s %10s%n",
                        name, n, time(median), time(fastest), memory(bytes), timeGrowth, memGrowth);
            }
            if (stoppedAt != null) System.out.printf("%-14s %s%n", name, stoppedAt);
            summary.add(String.format("%-14s time ~ %-28s memory ~ %s",
                    name, estimate(points, 1, 100_000), estimate(points, 2, 4 * 1024)));
        }

        System.out.println();
        System.out.println("Estimated complexity (rough - from measurements, not proof):");
        summary.forEach(s -> System.out.println("  " + s));
        System.out.println("  (time x / memory x = how much bigger than the previous size)");
    }

    // ---------- Big-O estimate ----------

    /*
     * If time = c * n^k, then log(time) = log(c) + k * log(n): a straight line in log-log.
     * The slope k of that line (least squares) is the exponent. Points below `minValue`
     * are ignored, because tiny numbers are mostly noise.
     */
    private static String estimate(List<double[]> points, int column, double minValue) {
        List<double[]> usable = new ArrayList<>();
        for (double[] p : points) {
            if (p[column] >= minValue) usable.add(p);
        }
        if (column == 2 && !points.isEmpty() && usable.isEmpty()) {
            boolean measured = points.stream().allMatch(p -> p[2] >= 0);
            return measured ? "O(1)               (tiny at every size)" : "n/a";
        }
        if (usable.size() < 2) return "too fast to estimate (use bigger sizes)";

        double sx = 0, sy = 0, sxx = 0, sxy = 0;
        for (double[] p : usable) {
            double x = Math.log(p[0]), y = Math.log(p[column]);
            sx += x;
            sy += y;
            sxx += x * x;
            sxy += x * y;
        }
        int m = usable.size();
        double k = (m * sxy - sx * sy) / (m * sxx - sx * sx);

        String label;
        // n log n grows only a little faster than n, so measurements can't reliably separate them
        if (k < 0.3) label = "O(1) or O(log n)";
        else if (k < 1.3) label = "O(n) or O(n log n)";
        else if (k < 2.5) label = "O(n^2)";
        else if (k < 3.5) label = "O(n^3)";
        else label = "worse than O(n^3)";
        return String.format("%-19s(n^%.2f)", label, k);
    }

    // ---------- measuring ----------

    private static void consume(Object result) {
        blackhole ^= System.identityHashCode(result);
    }

    /**
     * Bytes allocated so far by this thread, or -1 if the JVM doesn't support it.
     */
    private static long allocatedBytes() {
        try {
            return ((com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean())
                    .getCurrentThreadAllocatedBytes();
        } catch (Throwable t) {
            return -1;
        }
    }

    private static String time(double ns) {
        if (ns < 1_000) return String.format("%.0f ns", ns);
        if (ns < 1_000_000) return String.format("%.1f us", ns / 1_000);
        if (ns < 1_000_000_000) return String.format("%.2f ms", ns / 1_000_000);
        return String.format("%.2f s", ns / 1_000_000_000);
    }

    private static String memory(long bytes) {
        if (bytes < 0) return "n/a";
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.1f KB", bytes / 1024.0);
        return String.format("%.1f MB", bytes / (1024.0 * 1024));
    }

    // ---------- input helpers (same seed every run, so results are repeatable) ----------

    private static final Random RANDOM = new Random(42);

    /**
     * n random ints between -1,000,000 and 1,000,000
     */
    public static int[] randomArray(int n) {
        return randomArray(n, -1_000_000, 1_000_000);
    }

    /**
     * n random ints in [min, max]
     */
    public static int[] randomArray(int n, int min, int max) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = min + RANDOM.nextInt(max - min + 1);
        return a;
    }

    /**
     * n random ints, sorted ascending
     */
    public static int[] sortedArray(int n) {
        int[] a = randomArray(n);
        Arrays.sort(a);
        return a;
    }

    /**
     * n x n matrix of random ints in [0, 1000]
     */
    public static int[][] randomMatrix(int n) {
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = RANDOM.nextInt(1001);
        return m;
    }

    /**
     * random lowercase string of length n
     */
    public static String randomString(int n) {
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) sb.append((char) ('a' + RANDOM.nextInt(26)));
        return sb.toString();
    }
}