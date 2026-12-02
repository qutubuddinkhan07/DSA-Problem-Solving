package leetcode.arrays;

import benchmark.Benchmark;

/*
 * Run with the green ▶ next to main() in IntelliJ. Not run by `mvn test` or CI.
 *
 * @problem     LC 48 - Rotate Image
 * @benchmark   bruteForce vs optimal
 */
public class RotateImageBenchmark {

    public static void main(String[] args) {
        RotateImage sol = new RotateImage();

        Benchmark.of("LC 48 - Rotate Image", n -> Benchmark.randomMatrix(n))
                .sizes(250, 500, 1000, 2000)
                .approachVoid("bruteForce", sol::bruteForce)
                .approachVoid("optimal", sol::optimal)
                .run();
    }
}