# Lab & Assignment: Iteration & Accumulator Algorithms (`LoopAlgorithms.java`)

### Overview
This assignment focuses on constructing, tracing, and debugging `while` loops. You will implement standard AP iteration algorithms including cumulative accumulators, digit analysis, and input verification routines in `LoopAlgorithms.java`.

---

### Program Specifications

Implement the four static methods described below in `LoopAlgorithms.java`.

#### 1. `sumMultiples(int n, int divisor)`
* Calculates and returns the sum of all positive integers from `1` up to `n` (inclusive) that are evenly divisible by `divisor`.
* Precondition: `n > 0` and `divisor > 0`.
* Example: `sumMultiples(15, 3)` evaluates `3 + 6 + 9 + 12 + 15` and returns `45`.
* Example: `sumMultiples(10, 4)` evaluates `4 + 8` and returns `12`.

#### 2. `countDigits(int number)`
* Counts and returns the total number of digits in `number`.
* If `number == 0`, the method must return `1`.
* If `number < 0`, treat it as positive (e.g., `-482` has `3` digits).
* Use iterative integer division (`/= 10`) within a `while` loop.
* Example: `countDigits(82741)` returns `5`.
* Example: `countDigits(-905)` returns `3`.

#### 3. `sumDigits(int number)`
* Extracts each digit of `number` and returns the cumulative sum of all digits.
* Negative numbers should be treated as positive values (e.g., `-248` returns `2 + 4 + 8 = 14`).
* Use modulo (`% 10`) to extract the lowest digit and integer division (`/= 10`) to remove it.
* Example: `sumDigits(472)` returns `13`.
* Example: `sumDigits(0)` returns `0`.

#### 4. `collatzSequenceLength(int start)`
* Generates the Collatz sequence starting at `start` until it reaches `1`.
* In each step:
  * If the current value is even, divide it by `2` (`val /= 2`).
  * If the current value is odd, multiply it by `3` and add `1` (`val = 3 * val + 1`).
* The method returns the total number of steps taken to reach `1`.
* Precondition: `start >= 1`. If `start == 1`, return `0`.
* Example: For `start = 6`, the sequence is `6 -> 3 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1` (8 transitions). Returns `8`.

---

### Starter Template (`LoopAlgorithms.java`)

```java
public class LoopAlgorithms {

    /**
     * Sums all integers from 1 up to n (inclusive) that are divisible by divisor.
     */
    public static int sumMultiples(int n, int divisor) {
        int sum = 0;
        int current = 1;
        while (current <= n) {
            if (current % divisor == 0) {
                sum += current;
            }
            current++;
        }
        return sum;
    }

    /**
     * Counts the total number of digits in an integer.
     */
    public static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int num = Math.abs(number);
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    }

    /**
     * Sums all individual digits of an integer.
     */
    public static int sumDigits(int number) {
        int num = Math.abs(number);
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    /**
     * Calculates the number of steps to reach 1 in the Collatz sequence.
     */
    public static int collatzSequenceLength(int start) {
        int val = start;
        int steps = 0;
        while (val > 1) {
            if (val % 2 == 0) {
                val /= 2;
            } else {
                val = 3 * val + 1;
            }
            steps++;
        }
        return steps;
    }

    public static void main(String[] args) {
        System.out.println("=== Iteration Verification Suite ===");

        // Test 1: sumMultiples
        System.out.println("sumMultiples(15, 3): " + sumMultiples(15, 3) + " [Expected: 45]");
        System.out.println("sumMultiples(10, 4): " + sumMultiples(10, 4) + " [Expected: 12]");

        // Test 2: countDigits
        System.out.println("countDigits(82741): " + countDigits(82741) + " [Expected: 5]");
        System.out.println("countDigits(0): " + countDigits(0) + " [Expected: 1]");
        System.out.println("countDigits(-905): " + countDigits(-905) + " [Expected: 3]");

        // Test 3: sumDigits
        System.out.println("sumDigits(472): " + sumDigits(472) + " [Expected: 13]");
        System.out.println("sumDigits(0): " + sumDigits(0) + " [Expected: 0]");
        System.out.println("sumDigits(-248): " + sumDigits(-248) + " [Expected: 14]");

        // Test 4: collatzSequenceLength
        System.out.println("collatzSequenceLength(6): " + collatzSequenceLength(6) + " [Expected: 8]");
        System.out.println("collatzSequenceLength(1): " + collatzSequenceLength(1) + " [Expected: 0]");
    }
}
```
