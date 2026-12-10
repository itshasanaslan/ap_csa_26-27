/**
 * String Processing Algorithms: StringAlgorithms.java
 */
public class StringAlgorithms {

    /**
     * Counts the number of lowercase or uppercase vowels ('a', 'e', 'i', 'o', 'u')
     * in the given string.
     *
     * @param str the input string
     * @return total number of vowels in str
     */
    public static int countVowels(String str) {
        // TODO: Traverse str with substring(i, i + 1) and .equals(...)
        return 0;
    }

    /**
     * Returns a new String containing the characters of str in reverse order.
     *
     * @param str the input string
     * @return reversed copy of str
     */
    public static String reverseString(String str) {
        // TODO: Build a reversed String without mutating str
        return "";
    }

    /**
     * Counts how many times target appears in text (including overlapping matches).
     * Precondition: target.length() > 0
     *
     * @param text   the string to search
     * @param target the substring to count
     * @return number of occurrences of target in text
     */
    public static int countOccurrences(String text, String target) {
        // TODO: Use a sliding window with safe upper loop bounds
        return 0;
    }

    /**
     * Returns a new String with all occurrences of target removed from text.
     * Precondition: target.length() > 0
     *
     * @param text   the original string
     * @param target the substring to remove
     * @return text with every occurrence of target removed
     */
    public static String removeAll(String text, String target) {
        // TODO: Use a while loop with indexOf and substring
        return text;
    }

    public static void main(String[] args) {
        System.out.println("=== String Algorithms Verification Suite ===");

        // Test 1: countVowels
        System.out.println("countVowels(\"Computer Science\"): " + countVowels("Computer Science") + " [Expected: 6]");
        System.out.println("countVowels(\"RHYTHM\"): " + countVowels("RHYTHM") + " [Expected: 0]");

        // Test 2: reverseString
        System.out.println("reverseString(\"Java\"): " + reverseString("Java") + " [Expected: avaJ]");
        System.out.println("reverseString(\"racecar\"): " + reverseString("racecar") + " [Expected: racecar]");

        // Test 3: countOccurrences
        System.out.println("countOccurrences(\"banana\", \"ana\"): " + countOccurrences("banana", "ana") + " [Expected: 2]");
        System.out.println("countOccurrences(\"hello\", \"z\"): " + countOccurrences("hello", "z") + " [Expected: 0]");

        // Test 4: removeAll
        System.out.println("removeAll(\"mississippi\", \"is\"): " + removeAll("mississippi", "is") + " [Expected: mssippi]");
        System.out.println("removeAll(\"a b c d\", \" \"): " + removeAll("a b c d", " ") + " [Expected: abcd]");
    }
}
