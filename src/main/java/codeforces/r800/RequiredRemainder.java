package codeforces.r800;   // delete this line before submitting

import java.io.*;
import java.util.StringTokenizer;

/*
 * @problem     CF 1374A - Required Remainder
 * @link        https://codeforces.com/contest/1374/problem/A
 * @platform    codeforces
 * @rating      800
 * @topic       math
 * @pattern     math
 * @solved      alone
 * @date        2026-12-01
 * @revisit     no
 * @learned
 *   - n - n % x is the last multiple of x that is <= n
 */
public class RequiredRemainder {

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int t = in.nextInt();
        while (t-- > 0) {
            long x = in.nextLong();
            long y = in.nextLong();
            long n = in.nextLong();
            out.println(solve(x, y, n));
        }
        out.flush();
    }

    /*
     * Idea:   Go down to the last multiple of x (n - n % x) and add y.
     *         If that goes past n, step back one x.
     * Time:   O(1) per test case
     * Space:  O(1)
     */
    static long solve(long x, long y, long n) {
        long k = n - n % x + y;
        return k <= n ? k : k - x;
    }

    // Fast input: Scanner is too slow for large Codeforces inputs
    static class FastReader {
        private final BufferedReader br;
        private StringTokenizer st;

        FastReader(InputStream in) {
            this.br = new BufferedReader(new InputStreamReader(in));
        }

        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }

            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }
}