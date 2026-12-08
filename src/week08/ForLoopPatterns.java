package week08;

public class ForLoopPatterns {

    /**
     * Calculates the factorial of n (n!).
     * Precondition: n >= 0.
     *
     * @param n non-negative integer
     * @return n!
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
     *
     * @param n positive integer
     * @return number of positive divisors
     */
    public static int countDivisors(int n) {
        int count = 0;

        for (int i = 1; i <= n; i++ ) {
                if (n % i == 0) {
                    count++;
                }
        }


        return count;
    }   

    /**
     * Computes the alternating series sum 1 - 2 + 3 - 4 + ... +/- n.
     * Precondition: n >= 1.
     *
     * @param n positive upper bound
     * @return alternating sum
     */
    public static int alternatingSum(int n) {
        int sum = 0;
        for (int eachNumber = 1; eachNumber <= n; eachNumber++) {
            // test later
            if (eachNumber % 2 == 1) {
                sum += eachNumber;
            }
            else {
                sum -= eachNumber;
            }
        }

        return sum;
    }

    /**
     * Sums all even integers between low and high inclusive.
     *
     * @param low  lower bound of the range
     * @param high upper bound of the range
     * @return sum of all even integers in [low, high], or 0 if low > high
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
