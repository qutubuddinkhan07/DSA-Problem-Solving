# DSA Problem Solving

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
│   │   └── gfg/
│   │       ├── arrays/  recursion/  sorting/  bitmanipulation/
│   │
│   └── test/java/                  ← tests, same folders as main
│       └── leetcode/arrays/PascalTriangleTest.java
│
├── notes/                          ← longer explanations, dry-run images
│   └── leetcode/
│
├── CodeForces/                     ← stdin/stdout solutions, grouped by rating
│   ├── 800/
│   │   └── 1374A_Required_Remainder/
│   ├── 900/
│   └── 1000/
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
8. **Codeforces** stays outside Maven: `Rating/ProblemID_Problem_Name/` with the solution and an optional `problem.md`.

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

The goal isn't just to have the code. **The goal is to be able to understand it again when I come back months later.**

---

## 🔎 Searching the Repo

Run these from the repo root (Git Bash, macOS or Linux terminal). `-i` = ignore case, `-r` = all folders, `-l` = file
names only, `-n` = line numbers.

### Find a problem

```bash
grep -rni "@problem.*pascal" src/            # by name (finds solution AND test)
grep -rn  "@problem *LC 118\b" src/          # by LeetCode number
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

Add this to `~/.bashrc` (or `~/.zshrc` on macOS), then run `source ~/.bashrc`:

```bash
dsa() { grep -rni --include=*.java "@problem.*$*" src/; }
```

Now `dsa pascal` or `dsa LC 118` finds the problem from the repo root.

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