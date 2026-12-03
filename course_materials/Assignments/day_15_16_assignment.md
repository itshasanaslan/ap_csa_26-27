# Lab & Assignment: Definite Iteration & Sequence Patterns (`ForLoopPatterns.java`)

### Overview
This assignment explores definite iteration using Java `for` loops. You will implement standard numerical algorithms in `ForLoopPatterns.java`, including factorials, factor counters, alternating series, and range-based accumulators.

---

### Program Specifications

Implement the four static methods described below in `ForLoopPatterns.java`. Each method must be implemented using a `for` loop.

#### 1. `factorial(int n)`
* Calculates and returns the factorial of `n` (represented mathematically as $n! = 1 \times 2 \times \dots \times n$).
* Precondition: `n >= 0`.
* By mathematical definition, `0! = 1`.
* Example: `factorial(5)` evaluates `1 * 2 * 3 * 4 * 5` and returns `120`.
* Example: `factorial(0)` returns `1`.

#### 2. `countDivisors(int n)`
* Determines and returns the total number of positive divisors (factors) of `n`.
* Precondition: `n > 0`.
* Both `1` and `n` itself must be included in the count.
* Example: `countDivisors(12)` evaluates divisors `1, 2, 3, 4, 6, 12` and returns `6`.
* Example: `countDivisors(7)` evaluates divisors `1, 7` and returns `2` (prime number).

#### 3. `alternatingSum(int n)`
* Computes the alternating series sum up to `n`:
  $$S = 1 - 2 + 3 - 4 + 5 - 6 + \dots \pm n$$
* Precondition: `n >= 1`.
* Terms at odd positions are added; terms at even positions are subtracted.
* Example: `alternatingSum(4)` evaluates `1 - 2 + 3 - 4` and returns `-2`.
* Example: `alternatingSum(5)` evaluates `1 - 2 + 3 - 4 + 5` and returns `3`.

#### 4. `sumEvenInRange(int low, int high)`
* Calculates and returns the sum of all even integers in the range `[low, high]` (inclusive).
* If `low > high`, or if there are no even numbers in the range, return `0`.
* Example: `sumEvenInRange(3, 11)` evaluates `4 + 6 + 8 + 10` and returns `28`.
* Example: `sumEvenInRange(4, 4)` evaluates `4` and returns `4`.
* Example: `sumEvenInRange(5, 5)` returns `0`.

---

### Starter Template (`ForLoopPatterns.java`)

```java
public class ForLoopPatterns {

    /**
     * Calculates the factorial of n (n!).
     * Precondition: n >= 0.
     */
    public static int factorial(int n) {
        int product = 1;
        for (int i = 1; i <= n; i++) {
            product *= i;
        }
        return product;
    }

    /**
     * Counts all positive divisors of n from 1 up to n inclusive.
     * Precondition: n > 0.
     */
    public static int countDivisors(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * Computes the alternating series sum 1 - 2 + 3 - 4 + ... +/- n.
     * Precondition: n >= 1.
     */
    public static int alternatingSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                sum += i;
            } else {
                sum -= i;
            }
        }
        return sum;
    }

    /**
     * Sums all even integers between low and high inclusive.
     */
    public static int sumEvenInRange(int low, int high) {
        int sum = 0;
        for (int i = low; i <= high; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("=== For Loop Pattern Verification Suite ===");

        // Test 1: factorial
        System.out.println("factorial(5): " + factorial(5) + " [Expected: 120]");
        System.out.println("factorial(0): " + factorial(0) + " [Expected: 1]");

        // Test 2: countDivisors
        System.out.println("countDivisors(12): " + countDivisors(12) + " [Expected: 6]");
        System.out.println("countDivisors(7): " + countDivisors(7) + " [Expected: 2]");

        // Test 3: alternatingSum
        System.out.println("alternatingSum(4): " + alternatingSum(4) + " [Expected: -2]");
        System.out.println("alternatingSum(5): " + alternatingSum(5) + " [Expected: 3]");

        // Test 4: sumEvenInRange
        System.out.println("sumEvenInRange(3, 11): " + sumEvenInRange(3, 11) + " [Expected: 28]");
        System.out.println("sumEvenInRange(4, 4): " + sumEvenInRange(4, 4) + " [Expected: 4]");
        System.out.println("sumEvenInRange(5, 5): " + sumEvenInRange(5, 5) + " [Expected: 0]");
    }
}
```
