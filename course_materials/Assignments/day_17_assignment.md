# AP Computer Science A — Lab: Standard Algorithms (`StandardAlgorithms.java`)

### Overview
This assignment synthesizes conditional branching and repetition into standard AP algorithms without data structures. You will implement and test routines for tracking extremes, computing filtered averages, evaluating primality, and extracting numeric digits in `StandardAlgorithms.java`.

---

### Program Specifications

Implement the static methods described below in `StandardAlgorithms.java`.

#### 1. `digitRange(int number)`
* Computes and returns the range of digits in `number`, defined as `largest digit - smallest digit`.
* Precondition: `number` can be any integer (positive, negative, or zero).
* If `number == 0`, return `0` (range of single digit 0 is 0).
* If `number < 0`, evaluate using its absolute value (`Math.abs(number)`).
* Do not initialize `min` to 0. Use `Integer.MAX_VALUE` (or 9) for minimum tracking and `Integer.MIN_VALUE` (or 0) for maximum tracking, or seed with the first digit (`num % 10`).
* Use modulo (`% 10`) and division (`/= 10`) within a `while` loop.
* Example: `digitRange(7382)` processes digits 2, 8, 3, 7 (largest: 8, smallest: 2) and returns `8 - 2 = 6`.
* Example: `digitRange(-9401)` processes digits 1, 0, 4, 9 (largest: 9, smallest: 0) and returns `9 - 0 = 9`.
* Example: `digitRange(555)` returns `5 - 5 = 0`.

#### 2. `averageOfMultiples(int low, int high, int divisor)`
* Calculates and returns the floating-point average (`double`) of all integers in the closed interval `[low, high]` that are evenly divisible by `divisor`.
* Precondition: `low <= high` and `divisor != 0`.
* If no numbers in the specified range are divisible by `divisor`, return `0.0`.
* Guard against integer division truncation by casting before dividing: `(double) sum / count`.
* Example: `averageOfMultiples(1, 10, 3)` processes `3, 6, 9` (sum = 18, count = 3) and returns `6.0`.
* Example: `averageOfMultiples(1, 5, 2)` processes `2, 4` (sum = 6, count = 2) and returns `3.0`.

#### 3. `isPrime(int n)`
* Evaluates whether an integer `n` is prime. A prime number is an integer strictly greater than 1 whose only positive divisors are 1 and itself.
* Integers less than or equal to 1 must return `false`.
* Use a loop to test potential factors starting from 2 up to \\(\sqrt{n}\\). If a factor is found, terminate immediately and return `false`.
* Example: `isPrime(2)` returns `true`.
* Example: `isPrime(15)` returns `false`.
* Example: `isPrime(29)` returns `true`.

#### 4. `countPrimes(int low, int high)`
* Counts and returns the total number of prime integers that exist in the closed interval `[low, high]`.
* Precondition: `low <= high`.
* Utilize calls to `isPrime` inside the counting loop.
* Example: `countPrimes(1, 20)` evaluates numbers 1 through 20 (primes: 2, 3, 5, 7, 11, 13, 17, 19) and returns `8`.

#### 5. `collatzMax(int start)`
* Generates the Collatz sequence starting at `start` until it reaches `1`, and returns the maximum integer value encountered in the sequence.
* Precondition: `start >= 1`.
* In each step:
  * If the current value is even, divide by 2 (`val /= 2`).
  * If the current value is odd, multiply by 3 and add 1 (`val = 3 * val + 1`).
* Seed `max` with `start` before the loop, and update `max` whenever a higher value is generated.
* Example: `collatzMax(6)` generates `6 -> 3 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1` and returns `16`.
* Example: `collatzMax(1)` returns `1`.
* Example: `collatzMax(7)` reaches a peak of 52 and returns `52`.

---

### Starter Template (`StandardAlgorithms.java`)

```java
public class StandardAlgorithms {

    /**
     * Calculates the range of digits in an integer (maxDigit - minDigit).
     */
    public static int digitRange(int number) {
        // TODO: Track max and min digit using % 10 and /= 10
        return 0;
    }

    /**
     * Calculates the average of integers in [low, high] divisible by divisor.
     */
    public static double averageOfMultiples(int low, int high, int divisor) {
        // TODO: Accumulate sum and count, guarding against integer division
        return 0.0;
    }

    /**
     * Determines whether an integer is prime.
     */
    public static boolean isPrime(int n) {
        // TODO: Check primality with early termination
        return false;
    }

    /**
     * Counts the total number of prime integers in [low, high].
     */
    public static int countPrimes(int low, int high) {
        // TODO: Count primes by calling isPrime
        return 0;
    }

    /**
     * Returns the maximum value reached in the Collatz sequence.
     */
    public static int collatzMax(int start) {
        // TODO: Track maximum value reached before terminating at 1
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("=== Verification Test Harness ===");

        System.out.println("digitRange(7382): " + digitRange(7382) + " [Expected: 6]");
        System.out.println("digitRange(-9401): " + digitRange(-9401) + " [Expected: 9]");
        System.out.println("digitRange(555): " + digitRange(555) + " [Expected: 0]");

        System.out.println("averageOfMultiples(1, 10, 3): " + averageOfMultiples(1, 10, 3) + " [Expected: 6.0]");
        System.out.println("averageOfMultiples(1, 5, 2): " + averageOfMultiples(1, 5, 2) + " [Expected: 3.0]");

        System.out.println("isPrime(2): " + isPrime(2) + " [Expected: true]");
        System.out.println("isPrime(15): " + isPrime(15) + " [Expected: false]");
        System.out.println("countPrimes(1, 20): " + countPrimes(1, 20) + " [Expected: 8]");

        System.out.println("collatzMax(6): " + collatzMax(6) + " [Expected: 16]");
        System.out.println("collatzMax(1): " + collatzMax(1) + " [Expected: 1]");
        System.out.println("collatzMax(7): " + collatzMax(7) + " [Expected: 52]");
    }
}
```
