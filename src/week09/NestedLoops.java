package week09;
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
    // abstraction * * * * 
    public static void printRectangle(int rows, int cols, String symbol) {
        // TODO: Print rows lines, each with cols copies of symbol separated by spaces
       
        //for loop

        // OUTER LOOP
         for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // INNER LOOP
                // independent iteration
                System.out.print(symbol + " ");
            }
            System.out.println();
         }


    }

    /**
     * Prints n rows of space-separated integers starting at 0,
     * shrinking by 1 value on each subsequent row.
     * Precondition: n > 0
     *
     * @param n number of rows (and number of values on the first row)
     */ 
    // 0 1 2 3 / 0 1 2 / 0 1 / 0
// dependent nested  iteration
    public static void printNumberTriangle(int n) {
        // TODO: Use a dependent inner loop to print 0..j-1 on each row
        for (int j = n; j >= 1; j--){

                for (int c = 0; c < j; c++) {
                    System.out.print(c + " ");
                }

                System.out.println();
        }
    }

    /**
     * Returns true if any character appears more than once in str,
     * and false otherwise. Uses substring(i, i + 1) and .equals(...).
     *
     * @param str the input string
     * @return true if str contains at least one duplicate character; false otherwise
     */
       public static boolean hasDuplicateChars(String str) {
        for (int i = 0; i < str.length() - 1; i++) {
            String current = str.substring(i, i + 1);
            for (int j = i + 1; j < str.length(); j++) {
                if (current.equals(str.substring(j, j + 1))) {
                    return true;
                }
            }
        }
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

    // DID NOT IMPLEMENT DURING THE CLASS
      public static int countTriangleSteps(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                count++;
            }
        }
        return count;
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
