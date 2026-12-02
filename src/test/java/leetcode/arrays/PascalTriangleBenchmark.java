package leetcode.arrays;

import benchmark.Benchmark;

/*
 * Run with the green ▶ next to main() in IntelliJ. Not run by `mvn test` or CI.
 * (Big n overflows int, so the values are wrong - fine here, we only measure speed.)
 *
 * @problem     LC 118 - Pascal's Triangle
 * @benchmark   bruteForce vs better vs optimal
 */
public class PascalTriangleBenchmark {

    public static void main(String[] args) {
        PascalTriangle sol = new PascalTriangle();

        Benchmark.of("LC 118 - Pascal's Triangle", n -> n)      // the input is just the number n
                .sizes(250, 500, 1000, 2000)
                .approach("bruteForce", sol::bruteForce)
                .approach("better", sol::better)
                .approach("optimal", sol::optimal)
                .run();
    }
}