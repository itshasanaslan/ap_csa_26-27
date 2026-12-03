package week07;

public class LoopAlgorithms {

    /**
     * Sums all positive integers from 1 up to n (inclusive) that are divisible by divisor.
     * Precondition: n > 0 and divisor > 0.
     */
    public static int sumMultiples(int n, int divisor) {
        int sum = 0;
      
        return sum;
    }

    /**
     * Counts the total number of digits in an integer.
     * If number is 0, returns 1. Treats negative numbers as positive.
     */
    public static int countDigits(int number) {
       
        return 0;
    }

    /**
     * Extracts and sums all individual digits of an integer.
     * Treats negative numbers as positive.
     */
    public static int sumDigits(int number) {
        return 0;
    }

    /**
     * Calculates the number of transitions to reach 1 in the Collatz sequence.
     * Precondition: start >= 1. Returns 0 if start == 1.
     */
    public static int collatzSequenceLength(int start) {
        int steps = 0;

        while (start > 1 ) {
            if (start % 2 == 0) {
                start /= 2;
            }
            else  {
                    start *= 3;
                    start++;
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
