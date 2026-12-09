# DSA Problem Solving

[![CI](https://github.com/qutubuddinkhan07/DSA-Problem-Solving/actions/workflows/ci.yml/badge.svg)](https://github.com/qutubuddinkhan07/DSA-Problem-Solving/actions/workflows/ci.yml)

A collection of my Data Structures & Algorithms practice in **Java**.

I created this repository to keep track of the problems I solve, revisit problems I've struggled with, and gradually
build a stronger understanding of problem-solving patterns rather than just collecting solutions.

> **Practice → Understand → Revisit → Improve**

---

## 📌 What I'm Practicing

* Data Structures
* Algorithms
* Problem-solving patterns
* Time & Space Complexity
* Writing clean and readable Java solutions

### Topics

* Arrays
* Strings
* Hashing
* Two Pointers
* Sliding Window
* Prefix Sum
* Binary Search
* Linked Lists
* Stack & Queue
* Recursion & Backtracking
* Trees
* Graphs
* Greedy
* Dynamic Programming
* Sorting
* Bit Manipulation
* Math

---

## 🧩 Platforms

| Platform                                            | What I Practice                  |
|-----------------------------------------------------|----------------------------------|
| [LeetCode](https://leetcode.com/)                   | DSA & interview-style problems   |
| [Striver (takeUforward)](https://takeuforward.org/) | Structured DSA sheet & playlists |
| [GeeksforGeeks](https://www.geeksforgeeks.org/)     | DSA concepts & practice          |
| [Codeforces](https://codeforces.com/)               | Competitive programming          |

Each platform has its own package, because some problems only exist on one platform.

---

## 📂 Repository Structure

This is a **Maven** project: solutions go in `src/main/java`, JUnit tests go in `src/test/java`, and both use the same
package.

```text
DSA-Problem-Solving/
│
├── pom.xml
│
├── src/
│   ├── main/java/                  ← solutions
│   │   ├── leetcode/
│   │   │   ├── arrays/
│   │   │   ├── strings/
│   │   │   ├── hashing/
│   │   │   ├── twopointers/
│   │   │   ├── prefixsum/
│   │   │   ├── stack/
│   │   │   ├── linkedlist/
│   │   │   ├── recursion/
│   │   │   ├── bitmanipulation/
│   │   │   └── math/
│   │   ├── strivers/
│   │   │   ├── arrays/  hashing/  strings/  recursion/  sorting/  math/
│   │   ├── gfg/
│   │   │   ├── arrays/  recursion/  sorting/  bitmanipulation/
│   │   └── codeforces/             ← grouped by rating
│   │       ├── r800/  r900/  r1000/  div2/
│   │
│   └── test/java/                  ← tests, same folders as main
│       └── leetcode/arrays/PascalTriangleTest.java
│
├── notes/                          ← longer explanations, dry-run images, problem statements
│   ├── leetcode/
│   └── codeforces/
│
└── README.md
```

### Rules I follow to keep it tidy

1. **Path = `platform/topic/ProblemName.java`.** No extra sub-folders like `fundamentals/` or `medium/`.
2. **Package names are lowercase** and match the folder: `src/main/java/leetcode/arrays/` → `package leetcode.arrays;`
3. **Same topic names on every platform.** New topics (`slidingwindow`, `binarysearch`, `trees`, `graphs`, `dp`,
   `greedy`) get created when I solve the first problem for them.
4. **File by the technique, not the data type.** *Valid Parentheses* goes in `stack/`, not `strings/`.
5. **File name = public class name**, in PascalCase, with no spaces.
6. **One class per problem, one method per approach** (`bruteForce`, `better`, `optimal`). No `main` method; the test
   class runs everything.
7. **Helper classes need unique names** inside a package (e.g. `ListNode` once per package, not a `Node` in every file).
8. **Codeforces** is grouped by rating (`codeforces/r800/`), named by the problem title (`RequiredRemainder.java`), with
   the problem ID in `@problem CF 1374A - ...`. Problem statements go in `notes/codeforces/`.

### Running

```bash
mvn test                                   # run every test
mvn test -Dtest=PascalTriangleTest         # run one problem's tests
```

In IntelliJ: click the green ▶ next to a test class or test method.

---

## 📝 How I Write Each Problem

### ✅ Checklist for a new problem

1. Create `src/main/java/<platform>/<topic>/ProblemName.java` and copy in the **solution template** below.
2. Fill in the `@` header **before** coding: problem, link, platform, topic, your pattern guess.
3. Write each approach as its own method, from brute force to optimal, with its comment block.
4. Create `src/test/java/<platform>/<topic>/ProblemNameTest.java` from the **test template**.
5. Add the examples from the problem statement, then edge cases (empty input, single element, max size, negatives,
   duplicates).
6. Run the tests. All approaches must pass.
7. Fill in `@solved`, `@revisit` and `@learned`, then commit.

### Solution template

```java
package leetcode.arrays;          // must match the folder

import java.util.*;

/*
 * @problem     LC 118 - Pascal's Triangle
 * @link        https://leetcode.com/problems/pascals-triangle/
 * @platform    leetcode
 * @topic       arrays
 * @pattern     simulation, combinatorics
 * @difficulty  easy                      (easy | medium | hard)
 * @solved      alone                     (alone | hint | editorial)
 * @date        2026-11-12
 * @revisit     no                        (yes = I struggled, solve again later)
 * @learned
 *   - first and last element of every row is 1
 *   - nCr in O(r) without factorials: res = res * (n - i) / (i + 1)
 */
public class PascalTriangle {

    /*
     * Approach 1 - Brute Force
     * Idea:   Compute every cell independently with nCr.
     * Time:   O(n³)  - n rows × up to n cells × O(r) for each nCr
     * Space:  O(1) extra (the output list is not counted)
     */
    public List<List<Integer>> bruteForce(int numRows) {
        // ...
    }

    /*
     * Approach 2 - Better
     * Idea:   Build each row from the previous value: next = prev * (row - col) / col
     * Time:   O(n²)  - each cell computed in O(1)
     * Space:  O(1) extra
     */
    public List<List<Integer>> better(int numRows) {
        // ...
    }

    /*
     * Approach 3 - Optimal
     * Idea:   Each cell = sum of the two cells directly above it.
     * Time:   O(n²)  - every cell is created once
     * Space:  O(1) extra
     */
    public List<List<Integer>> optimal(int numRows) {
        // ...
    }
}
```

**Writing complexity correctly:**

* Write it in terms of the **input** (`n = numRows`), not a made-up `m` that actually depends on `n`.
* Give the reason after the dash: *what* is repeated *how many* times.
* For **space**, count only **extra** memory. Say separately if the output itself is large.
* Only mention the recursion stack when the method actually uses recursion.

**Header tag rules** (they make the search commands below work):

* Every tag starts with `@` and sits at the start of a comment line: ` * @topic  arrays`.
* Values are **lowercase** and use the **same words every time**: `@topic` = the folder name, `@pattern` = one of
  `two pointers`, `sliding window`, `binary search`, `prefix sum`, `hashing`, `stack`, `monotonic stack`,
  `recursion`, `backtracking`, `dp`, `greedy`, `bfs`, `dfs`, `simulation`, `math`, `bit manipulation` (comma-separated
  if several).
* `@problem` is identical in the solution and its test, so one search finds both.
* Use a plain `/* */` comment, not `/** */`. Javadoc treats `@` lines in `/** */` as Javadoc tags.

### Test template

```java
package leetcode.arrays;          // same package as the solution

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;
import java.util.function.IntFunction;

import org.junit.jupiter.api.Test;

/*
 * @problem     LC 118 - Pascal's Triangle
 * @solution    leetcode.arrays.PascalTriangle
 * @approaches  bruteForce, better, optimal
 * @cases       examples, single row, max input (n = 30)
 */
class PascalTriangleTest {

    private final PascalTriangle sol = new PascalTriangle();

    // Add every approach here, so each test checks all of them
    private Map<String, IntFunction<List<List<Integer>>>> approaches() {
        return Map.of(
                "bruteForce", sol::bruteForce,
                "better", sol::better,
                "optimal", sol::optimal);
    }

    @Test
    void example1() {
        List<List<Integer>> expected = List.of(
                List.of(1), List.of(1, 1), List.of(1, 2, 1),
                List.of(1, 3, 3, 1), List.of(1, 4, 6, 4, 1));
        approaches().forEach((name, fn) -> assertEquals(expected, fn.apply(5), name));
    }

    @Test
    void singleRow() {
        approaches().forEach((name, fn) ->
                assertEquals(List.of(List.of(1)), fn.apply(1), name));
    }

    @Test
    void allApproachesAgreeOnMaxInput() {
        List<List<Integer>> expected = sol.optimal(30);
        approaches().forEach((name, fn) -> assertEquals(expected, fn.apply(30), name));
    }
}
```

**Matching the method's shape in `approaches()`** (use these so you always call `fn.apply(...)`):

| Method signature                        | Type in the `Map`                   | Call it with                         |
|-----------------------------------------|-------------------------------------|--------------------------------------|
| `int f(int[] nums)`                     | `Function<int[], Integer>`          | `fn.apply(nums)`                     |
| `boolean f(String s)`                   | `Function<String, Boolean>`         | `fn.apply(s)`                        |
| `List<List<Integer>> f(int n)`          | `IntFunction<List<List<Integer>>>`  | `fn.apply(n)`                        |
| `int[] f(int[] nums, int target)`       | `BiFunction<int[], Integer, int[]>` | `fn.apply(nums, target)`             |
| `void f(int[] nums)` (changes in place) | `Consumer<int[]>`                   | `fn.accept(copy)`, then check `copy` |

For arrays, compare with `assertArrayEquals(expected, actual, name)`.
If a method **changes the input array**, pass a copy to each approach: `fn.apply(nums.clone())`.

### Codeforces template

Same idea as LeetCode, kept simple:

* `main()` reads the input with `FastReader` and prints the answers.
* `solve()` gets the **already-parsed values** as parameters and returns the answer. It never reads input itself.

Because `solve()` takes plain values, the test calls it directly with each sample from the problem page.

```java
package codeforces.r800;   // delete this line before submitting

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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
            br = new BufferedReader(new InputStreamReader(in));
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
```

```java
package codeforces.r800;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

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
```

**Submitting:** copy the file, **delete the `package` line**, and submit. Codeforces accepts any class name.

**`FastReader`** reads one line at a time and splits it into tokens only when needed, so `nextInt()` / `nextLong()` work
whether the numbers are on one line or spread over several. It is much faster than `Scanner` on large inputs. Copy the
class into every new Codeforces solution, and add `nextDouble()` or `nextLine()` if a problem needs them.

### Benchmarking approaches (time, memory, estimated Big-O)

`src/test/java/benchmark/Benchmark.java` compares any approaches at growing input sizes.
Create `<Problem>Benchmark.java` next to the test, then run it with the green ▶ next to `main()`.
It is **not** run by `mvn test` or CI, because timing on shared machines is unreliable.

```java
public static void main(String[] args) {
    RotateImage sol = new RotateImage();

    Benchmark.of("LC 48 - Rotate Image", n -> Benchmark.randomMatrix(n))  // builds a fresh input of size n
            .sizes(250, 500, 1000, 2000)                                 // double each time
            .approachVoid("bruteForce", sol::bruteForce)                 // void methods
            .approachVoid("optimal", sol::optimal)
            .run();
}
```

| Method returns          | Use                       | Example                                              |
|-------------------------|---------------------------|------------------------------------------------------|
| a value                 | `.approach(name, fn)`     | `.approach("hashMap", nums -> sol.twoSum(nums, -1))` |
| nothing (changes input) | `.approachVoid(name, fn)` | `.approachVoid("optimal", sol::optimal)`             |

Input helpers: `randomArray(n)`, `randomArray(n, min, max)`, `sortedArray(n)`, `randomMatrix(n)`, `randomString(n)`, or
`n -> n` when the input is just a number.
Options: `.warmup(3)`, `.runs(5)`, `.timeLimitMs(2000)`.

Reading the result: `time x` / `memory x` show how many times bigger each size is than the previous one. When n
doubles, ~2x means O (n), ~4x means O (n²), ~8x means O (n³).
Memory counts **everything the method creates, including the returned result**, so it can be higher than LeetCode's
"extra space".
The estimate cannot separate O (n) from O (n log n), and O (log n) usually shows as "too fast to estimate".

The goal isn't just to have the code. **The goal is to be able to understand it again when I come back months later.**

---

## 🔎 Searching the Repo

Run these from the repo root (Git Bash, macOS or Linux terminal). `-i` = ignore case, `-r` = all folders, `-l` = file
names only, `-n` = line numbers.

### Find a problem

```bash
grep -rni "@problem.*pascal" src/            # by name (finds solution AND test)
grep -rn  "@problem *LC 118\b" src/          # by LeetCode number
grep -rn  "@problem *CF 1374A" src/           # by Codeforces ID
find src -iname "*pascal*"                   # by file name
```

### By topic, package or pattern

```bash
grep -rli "@topic *arrays" src/main                  # topic, across all platforms
grep -rh  "@problem" src/main/java/leetcode/arrays   # list every problem in one package
grep -rl  "^package leetcode.arrays;" src            # every file in a package (main + test)
grep -rli "@pattern.*two pointers" src/main          # by pattern
grep -rli "@pattern.*dp" src/main
```

### By how it went

```bash
grep -rli "@revisit *yes" src/main             # problems to solve again
grep -rli "@solved *editorial" src/main        # needed the editorial
grep -rli "@difficulty *hard" src/main         # all hard problems
grep -rl  "@rating *900" src/main              # Codeforces problems of one rating
grep -rn  "@date *2026-11" src/main            # solved in November 2026
```

### Tests

```bash
grep -rni "@cases.*empty" src/test             # tests that cover empty input
grep -rn  "@approaches" src/test               # which approaches each test checks
mvn test -Dtest=PascalTriangleTest             # run one problem's tests
mvn test -Dtest='leetcode/arrays/*Test'        # run a whole package
```

### Progress and housekeeping

```bash
# how many problems per topic
grep -rh "@topic" src/main | awk '{print $3}' | sort | uniq -c | sort -rn

# how many problems per platform
grep -rh "@platform" src/main | awk '{print $3}' | sort | uniq -c

# solutions that don't have a test yet
find src/main/java -name '*.java' | while read -r f; do t="${f/src\/main/src/test}"; [ -f "${t%.java}Test.java" ] || echo "$f"; done

# old files that don't have the @ header yet
grep -rL "@problem" src/main --include=*.java
```

### Optional: a one-word shortcut

The `dsa` search shortcut is set up together with the others, in **Shortcuts: one-time setup** (CI section).

Now `dsa pascal` or `dsa LC 118` finds the problem from the repo root.

---

## ⚙️ CI: Tests Must Pass Before Merging

Every push and pull request runs [`.github/workflows/ci.yml`](.github/workflows/ci.yml) on GitHub Actions, which
compiles everything and runs all tests (`mvn test`).
`main` is protected, so a pull request **can't be merged unless every test passes**.

### My workflow: one branch per study session

One branch per **session**, one commit per **problem**, one pull request per **session**.
The branch always starts from an up-to-date `main` and is deleted after merging, so it never goes stale.

**1. Start a session**

```bash
git switch main
git pull                                   # get the latest main from GitHub
git switch -c practice/2026-12-02-arrays   # practice/<date>-<topic or platform>
```

**2. After each problem, commit it** (solution + test together)

```bash
git add -A
git commit -m "Add LC 119 Pascal's Triangle II with tests"
```

Commit message formats:

| Change                     | Message                                            |
|----------------------------|----------------------------------------------------|
| New problem                | `Add LC 119 Pascal's Triangle II with tests`       |
| Codeforces / GFG / Striver | `Add CF 1374A Required Remainder with tests`       |
| New approach to an old one | `Add optimal approach to LC 118 Pascal's Triangle` |
| Bug fix                    | `Fix nCr divisor in LC 119 Pascal's Triangle II`   |
| More tests                 | `Add edge-case tests for LC 1 Two Sum`             |
| Notes / README             | `Update notes for LC 78 Subsets`                   |

**3. End of session: push and open one pull request**

```bash
git push -u origin practice/2026-12-02-arrays
```

On GitHub, click **Compare & pull request**. Title: `Practice 2026-12-02: arrays (3 problems)`. The description is
pre-filled from `.github/pull_request_template.md`: fill one table row per problem.
Wait for ✅ **Build and test**, then **Merge pull request** (use *Create a merge commit* so each problem keeps its own
commit) and **Delete branch**.

**4. Clean up**

```bash
git switch main
git pull
git branch -d practice/2026-12-02-arrays
```

**Didn't finish in one session?** Push the branch anyway (`git push`), and next time continue on it:

```bash
git switch practice/2026-12-02-arrays
git pull origin main                       # bring in anything merged into main since
```

### Shortcuts: one-time setup

These save typing for the routine above. Set them up once per computer.

**1. Open the Bash config file** (in Git Bash):

```bash
notepad ~/.bashrc
```

If Notepad asks to create the file, click **Yes**.

**2. Paste these lines at the end, then save and close Notepad:**

```bash
# ---- DSA repo shortcuts ----
# dsa-start arrays   -> updates main, creates practice/<today>-arrays
dsa-start() { git switch main && git pull && git switch -c "practice/$(date +%F)${1:+-$1}"; }

# dsa-push           -> end of session: pushes the current branch (then open the PR on GitHub)
dsa-push() { git push -u origin HEAD; }

# dsa-done           -> after merging on GitHub: updates main, deletes the session branch
#                       locally, and forgets branches already deleted on GitHub
dsa-done() { local b; b="$(git branch --show-current)"; git switch main && git pull --prune && git branch -d "$b"; }

# dsa pascal         -> search problems by name (run from the repo root)
dsa() { grep -rni --include=*.java "@problem.*$*" src/; }
```

**How `dsa-start` names the branch**

The word after `dsa-start` becomes part of the branch name. **Always type a topic** so you can tell sessions apart:

| You type               | Branch created                    |
|------------------------|-----------------------------------|
| `dsa-start arrays`     | `practice/2026-12-02-arrays`      |
| `dsa-start cf`         | `practice/2026-12-02-cf`          |
| `dsa-start` (no topic) | `practice/2026-12-02` (date only) |

**Second session on the same day?** Use a different topic or add a number (`dsa-start arrays-2`), so it doesn't reuse
the morning's branch name.
If the name already exists on your computer, `dsa-start` stops with `fatal: a branch named ... already exists`. Nothing
breaks: you stay on `main`; run it again with another topic.

**3. Load them into the current window:**

```bash
source ~/.bashrc
```

New Git Bash windows load them automatically from now on.

**4. Check they work:**

```bash
type dsa-start          # should print the function, not "not found"
```

**If a new Git Bash window says `dsa-start: command not found`**, Git Bash isn't reading `~/.bashrc` on startup. Fix it
once with:

```bash
echo 'source ~/.bashrc' >> ~/.bash_profile
```

**Safety notes**

* Run them from the repo folder (`cd "/d/DSA Problem Solving"`).
* Commit or stash your work before `dsa-start`: it switches to `main`, and Git refuses to switch if uncommitted changes
  would be overwritten.
* Only run `dsa-done` **after** the pull request is merged. If it says `the branch ... is not fully merged`, check on
  GitHub that the PR was merged. If it was merged with *Squash and merge*, delete the branch with
  `git branch -D <branch-name>`.
* To change or remove a shortcut later, edit `~/.bashrc` again and run `source ~/.bashrc`.

**Tip:** on GitHub, go to **Settings → General → Pull Requests** and tick **Automatically delete head branches**, so the
branch on GitHub is deleted as soon as you merge.

---

## 📈 Progress

I'm currently working through DSA consistently alongside my Java development preparation.

### Current Focus

* [ ] Arrays & Strings
* [ ] Basic Hashing
* [ ] Basic Linked Lists
* [ ] Binary Search
* [ ] Stack & Queue
* [ ] Trees
* [ ] Graphs
* [ ] Dynamic Programming

This section will be updated as I progress.

---

## 🎯 Why This Repository?

I'm preparing for software engineering roles and want to become better at solving unfamiliar problems rather than
relying on memorized solutions.

Some problems take minutes.

Some take hours.

Some need to be revisited several times before the idea actually sticks.

I'm keeping all of them here because the difficult ones are often the ones that teach me the most.

---

## 🔄 My Approach

When solving a problem, I generally try to follow this process:

1. Understand the problem completely.
2. Think about a brute-force solution.
3. Look for patterns or constraints that can improve it.
4. Implement the solution.
5. Analyze time and space complexity.
6. Revisit the problem if I struggled with it.
7. Try to remember the idea rather than memorize the code.

---

## 🚧 Still a Work in Progress

This repository is not meant to represent that I've mastered DSA.

It's simply a record of the problems I'm solving and the things I'm learning along the way.

The folder will grow as I do.

---

**Language:** Java **Primary Goal:** Become a better problem solver and prepare for software engineering interviews.

> One problem at a time.