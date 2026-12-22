/**
 * Nested Iteration & Run-Time Analysis: NestedLoops.java
 */
public class NestedLoops {

    /**
     * Prints a grid with the specified number of rows and columns
     * using the given symbol separated by single spaces.
     * Precondition: rows >= 0, cols >= 0
     *
     * @param rows   number of rows to print
     * @param cols   number of symbols per row
     * @param symbol the string symbol to print
     */
    public static void printRectangle(int rows, int cols, String symbol) {
        // TODO: Print rows lines, each with cols copies of symbol separated by spaces
    }

    /**
     * Prints n rows of space-separated integers starting at 0,
     * shrinking by 1 value on each subsequent row.
     * Precondition: n > 0
     *
     * @param n number of rows (and number of values on the first row)
     */
    public static void printNumberTriangle(int n) {
        // TODO: Use a dependent inner loop to print 0..j-1 on each row
    }

    /**
     * Returns true if any character appears more than once in str,
     * and false otherwise. Uses substring(i, i + 1) and .equals(...).
     *
     * @param str the input string
     * @return true if str contains at least one duplicate character; false otherwise
     */
    public static boolean hasDuplicateChars(String str) {
        // TODO: Compare each character at i with every character at j > i
        return false;
    }

    /**
     * Computes and returns the statement execution count of the inner body
     * of a dependent nested loop where outer i runs from 1 to n inclusive
     * and inner j runs from 1 to i inclusive.
     * Precondition: n >= 0
     *
     * @param n upper bound of the outer loop
     * @return total number of inner-loop iterations executed
     */
    public static int countTriangleSteps(int n) {
        // TODO: Count total inner-loop executions for i = 1..n, j = 1..i
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("=== Nested Loops Verification Suite ===");

        // Test 1: printRectangle
        System.out.println("printRectangle(2, 4, \"*\"):");
        printRectangle(2, 4, "*");
        System.out.println("[Expected: 2 rows of '* * * * ']");

        // Test 2: printNumberTriangle
        System.out.println("printNumberTriangle(4):");
        printNumberTriangle(4);
        System.out.println("[Expected: 4 rows: 0 1 2 3 / 0 1 2 / 0 1 / 0]");

        // Test 3: hasDuplicateChars
        System.out.println("hasDuplicateChars(\"code\"): " + hasDuplicateChars("code") + " [Expected: false]");
        System.out.println("hasDuplicateChars(\"java\"): " + hasDuplicateChars("java") + " [Expected: true]");
        System.out.println("hasDuplicateChars(\"a\"): " + hasDuplicateChars("a") + " [Expected: false]");

        // Test 4: countTriangleSteps
        System.out.println("countTriangleSteps(5): " + countTriangleSteps(5) + " [Expected: 15]");
        System.out.println("countTriangleSteps(0): " + countTriangleSteps(0) + " [Expected: 0]");
    }
}
