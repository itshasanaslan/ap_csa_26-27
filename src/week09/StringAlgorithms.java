/**
 * String Processing Algorithms: StringAlgorithms.java
 */
public class StringAlgorithms {

    /**
     * String Manipulation
     * Strings are immutable
     * String s = "1";
     * s = "aaaa";
     * String "Hello I am " + 5 + " years old";
     * Counts the number of lowercase or uppercase vowels ('a', 'e', 'i', 'o', 'u')
     * in the given string.
     *
     * @param str the input string
     * @return total number of vowels in str
     */
    public static int countVowels(String str) {
        // TODO: Traverse str with substring(i, i + 1) and .equals(...)
        // emir and inci are in the class right now.
        int count = 0;
        str = str.toLowerCase();

        for (int letter = 0; letter < str.length(); letter++) {
            String currentLetter = str.substring(letter, letter + 1);
            if (currentLetter.equals("a") || currentLetter.equals("e") ||
                    currentLetter.equals("i") || currentLetter.equals("o") ||
                    currentLetter.equals("u")) {
                count++;
            }
        }

        return count;
    }

    /**
     * Returns a new String containing the characters of str in reverse order.
     *
     * @param str the input string
     * @return reversed copy of str
     */
    public static String reverseString(String text) {
        // TODO: Build a reversed String without mutating str
        // text = "Hello my name is Kaan.";
        // have a piece of paper
        // go to the last letter. Starting from the right to the left.
        // go by one and write it on the piece of paper
        // emir
        // the string that is the same as reserved = palindrome
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            String currentLetter = text.substring(i, i + 1);
            reversed += currentLetter;
        }

        return reversed;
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

        int count = 0;
        int lengthOfTarget = target.length();
        text = text.toLowerCase();
        target = target.toLowerCase();
        for (int i = 0; i <= text.length() - lengthOfTarget; i++) {
            String currentPhrase = text.substring(i, i + lengthOfTarget);
            if (target.equals(currentPhrase)) {
                count++;
            }
        }
        return count;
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
        // text = "missisipi", target = "is"
        // human compiler
        // TODO: Use a while loop with indexOf and substring

        // missisipi

        int pos = text.indexOf(target);

        while (pos != -1) {
            text = text.substring(0, pos) + text.substring(pos + target.length());
            pos = text.indexOf(target);
        }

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
        System.out.println(
                "countOccurrences(\"banana\", \"ana\"): " + countOccurrences("banana", "ana") + " [Expected: 2]");
        System.out.println("countOccurrences(\"hello\", \"z\"): " + countOccurrences("hello", "z") + " [Expected: 0]");

        // Test 4: removeAll
        System.out.println(
                "removeAll(\"mississippi\", \"is\"): " + removeAll("mississippi", "is") + " [Expected: mssippi]");
        System.out.println("removeAll(\"a b c d\", \" \"): " + removeAll("a b c d", " ") + " [Expected: abcd]");
    }
}
