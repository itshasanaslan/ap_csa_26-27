# AP Computer Science A — Lab & Practice: Nested Iteration & Run-Time Analysis (`NestedLoops.java`)

### Overview
This assignment practices writing and tracing nested `for` and `while` loops (Topic 2.11) and calculating statement execution counts (Topic 2.12). All methods use primitive parameters, `String` methods, and console output—no arrays are used.

---

### Part 1: Program Specifications (`NestedLoops.java`)

#### 1. `printRectangle(int rows, int cols, String symbol)`
* Prints a grid with `rows` rows and `cols` columns of `symbol` separated by single spaces.
* Place `System.out.println()` at the end of each row (inside the outer loop, after the inner loop).
* Example: `printRectangle(2, 4, "*")` prints:
  ```text
  * * * * 
  * * * * 
  ```

#### 2. `printNumberTriangle(int n)`
* Prints `n` rows of space-separated integers starting at `0`, shrinking by 1 value each row.
* Precondition: `n > 0`.
* Example: `printNumberTriangle(4)` prints:
  ```text
  0 1 2 3 
  0 1 2 
  0 1 
  0 
  ```

#### 3. `hasDuplicateChars(String str)`
* Uses nested loops and `str.substring(i, i + 1)` with `.equals(...)` to return `true` if any character appears more than once in `str`, and `false` otherwise.
* Start the inner loop at `j = i + 1` so a character is never compared against itself.
* Example: `hasDuplicateChars("banana")` returns `true`.
* Example: `hasDuplicateChars("java")` returns `true`; `hasDuplicateChars("code")` returns `false`.

#### 4. `countTriangleSteps(int n)`
* Computes and returns the **statement execution count** of the inner body of a dependent nested loop where `i` runs from `1` to `n` inclusive and `j` runs from `1` to `i` inclusive.
* Precondition: `n >= 0`.
* Example: `countTriangleSteps(5)` returns `15` (`1 + 2 + 3 + 4 + 5`).
* Example: `countTriangleSteps(0)` returns `0`.

---

### Part 2: Execution Count & Error Analysis Drills

1. **Statement Execution Count Drill:** How many times does `total++;` execute in each snippet?
   * **Snippet A:**
     ```java
     for (int a = 0; a < 5; a++) {
         for (int b = 2; b <= 6; b++) {
             total++;
         }
     }
     ```
     * Execution count: __________
   * **Snippet B:**
     ```java
     int x = 10;
     while (x > 0) {
         for (int y = 0; y < 3; y++) {
             total++;
         }
         x -= 4;
     }
     ```
     * Execution count: __________

2. **Error Analysis — Buggy `while` Grid:**
   ```java
   int r = 1;
   int c = 1;
   while (r <= 3) {
       while (c <= 4) {
           System.out.print("#");
           c++;
       }
       System.out.println();
       r++;
   }
   ```
   * **Issue:** _______________________________________________________
   * **Fix:** _________________________________________________________

---

### Starter Template (`NestedLoops.java`)

```java
public class NestedLoops {

    public static void printRectangle(int rows, int cols, String symbol) {
        // TODO: Print rows lines, each with cols copies of symbol
    }

    public static void printNumberTriangle(int n) {
        // TODO: Use a dependent inner loop to print 0..j-1 on each row
    }

    public static boolean hasDuplicateChars(String str) {
        // TODO: Compare each character at i with every character at j > i
        return false;
    }

    public static int countTriangleSteps(int n) {
        // TODO: Count total inner-loop executions for i=1..n, j=1..i
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("=== Nested Loops Verification ===");
        printRectangle(2, 4, "*");
        System.out.println("---");
        printNumberTriangle(4);
        System.out.println("hasDuplicateChars(\"code\"): " + hasDuplicateChars("code"));
        System.out.println("hasDuplicateChars(\"java\"): " + hasDuplicateChars("java"));
        System.out.println("countTriangleSteps(5): " + countTriangleSteps(5));
    }
}
```
