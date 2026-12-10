package week09;

/**
 * Standard Selection & Iteration Algorithms: StandardAlgorithms.java
 * Focus: Algorithms without data structures (Unit 2)
 */
public class StandardAlgorithms {

    /**
     * Calculates the range of digits in an integer, defined as
     * the largest digit minus the smallest digit (maxDigit - minDigit).
     *
     * @param number any integer (positive, negative, or zero)
     * @return difference between maximum and minimum digits [0..9]
     */
    public static int digitRange(int number) {
        if (number == 0) {
            return 0;
        }
        int num = Math.abs(number);
        int maxDigit = Integer.MIN_VALUE;
        int minDigit = Integer.MAX_VALUE;

        while (num > 0) {
            int digit = num % 10;
            if (digit > maxDigit) {
                maxDigit = digit;
            }
            if (digit < minDigit) {
                minDigit = digit;
            }
            num /= 10;
        }
        return maxDigit - minDigit;
    }

    /**
     * Calculates the average of all integers in [low, high] inclusive
     * that are evenly divisible by divisor.
     *
     * @param low     lower bound of the range
     * @param high    upper bound of the range
     * @param divisor the divisor to test divisibility
     * @return floating-point average of matching numbers, or 0.0 if none exist
     */
    public static double averageOfMultiples(int low, int high, int divisor) {
        // store a sum
        int sum = 0;
        // store counter
        int counter = 0;

        /**
         * iteration:
         * if divided by divisor:
         * add to sum and increment the counter
         */

        for (int i = low; i <= high; i++) {
            if (i % divisor == 0) {
                sum += i;
                counter++;
            }
        }

        if (counter == 0) {
            return 0.0;
        }

        double average = (double) sum / counter;
        return average;

    }

    /**
     * Determines whether an integer is prime.
     *
     * @param n integer to evaluate
     * @return true if n is prime, false otherwise
     */
    public static boolean isPrime(int n) {
        return false;
    }

    /**
     * Counts how many prime numbers exist in the range [low, high] inclusive.
     *
     * @param low  lower bound
     * @param high upper bound
     * @return count of prime numbers
     */
    public static int countPrimes(int low, int high) {
        return 0;
    }

    /**
     * Finds and returns the maximum value reached during the Collatz sequence
     * starting at start until it reaches 1.
     *
     * @param start starting integer (precondition: start >= 1)
     * @return the maximum integer encountered in the sequence
     */
    public static int collatzMax(int start) {
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("=== Verification Test Harness ===");

        // Test 1: digitRange
        System.out.println("digitRange(7382): " + digitRange(7382) + " [Expected: 6]");
        System.out.println("digitRange(-9401): " + digitRange(-9401) + " [Expected: 9]");
        System.out.println("digitRange(555): " + digitRange(555) + " [Expected: 0]");
        System.out.println("digitRange(0): " + digitRange(0) + " [Expected: 0]");

        // Test 2: averageOfMultiples
        System.out.println("averageOfMultiples(1, 10, 3): " + averageOfMultiples(1, 10, 3) + " [Expected: 6.0]");
        System.out.println("averageOfMultiples(1, 5, 2): " + averageOfMultiples(1, 5, 2) + " [Expected: 3.0]");
        System.out.println("averageOfMultiples(10, 14, 7): " + averageOfMultiples(10, 14, 7) + " [Expected: 14.0]");

        // Test 3: isPrime & countPrimes
        System.out.println("isPrime(2): " + isPrime(2) + " [Expected: true]");
        System.out.println("isPrime(15): " + isPrime(15) + " [Expected: false]");
        System.out.println("isPrime(29): " + isPrime(29) + " [Expected: true]");
        System.out.println("countPrimes(1, 20): " + countPrimes(1, 20) + " [Expected: 8]");

        // Test 4: collatzMax
        System.out.println("collatzMax(6): " + collatzMax(6) + " [Expected: 16]");
        System.out.println("collatzMax(1): " + collatzMax(1) + " [Expected: 1]");
        System.out.println("collatzMax(7): " + collatzMax(7) + " [Expected: 52]");
    }
}
