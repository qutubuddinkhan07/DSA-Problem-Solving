package codeforces.r800;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * @problem     CF 1374A - Required Remainder
 * @solution    codeforces.r800.RequiredRemainder
 * @cases       sample test, k exactly n, overshoot
 */
class RequiredRemainderTest {

    @Test
    void sampleTest() {
        // each line of the sample input -> its expected output
        assertEquals(12339, RequiredRemainder.solve(7, 5, 12345));
        assertEquals(0, RequiredRemainder.solve(5, 0, 4));
        assertEquals(15, RequiredRemainder.solve(10, 5, 15));
        assertEquals(54306, RequiredRemainder.solve(17, 8, 54321));
        assertEquals(999999995, RequiredRemainder.solve(499999993, 9, 1000000000));
        assertEquals(185, RequiredRemainder.solve(10, 5, 187));
        assertEquals(999999998, RequiredRemainder.solve(2, 0, 999999999));
    }

    @Test
    void answerIsExactlyN() {
        assertEquals(15, RequiredRemainder.solve(10, 5, 15));
    }

    @Test
    void firstGuessGoesPastN() {
        // 18 - 18 % 10 + 9 = 19 > 18, so step back to 9
        assertEquals(9, RequiredRemainder.solve(10, 9, 18));
    }
}