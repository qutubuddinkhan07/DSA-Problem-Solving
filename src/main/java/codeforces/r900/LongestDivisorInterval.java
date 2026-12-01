package codeforces.r900;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/*
 * @problem     CF 1855B - Longest Divisor Interval
 * @link        https://codeforces.com/problemset/problem/1855/B
 * @platform    codeforces
 * @rating      900
 * @topic       
 * @pattern     
 * @solved      
 * @revisit     
 */
public class LongestDivisorInterval {
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static final PrintWriter out = new PrintWriter(System.out);

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder res = new StringBuilder();
        while (t-- > 0) {
            long n = Long.parseLong(br.readLine().trim());
            int i = 1;
            while (n % i == 0)  // O(60)
                i++;
            res.append(i - 1).append("\n");
        }
        out.println(res);
        out.flush();
        br.close();

        // Time complexity: O(60) ~ O(log n)
        // Space Complexity: O(1)
    }
}
