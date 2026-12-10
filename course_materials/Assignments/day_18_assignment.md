# AP Computer Science A — Lab & Practice: String Algorithms (`StringAlgorithms.java`)

### Overview
This assignment focuses on developing and tracing iterative `String` algorithms using only AP-subset `String` methods (`length()`, `substring()`, `indexOf()`, and `equals()`). Implement the four methods in `StringAlgorithms.java`, then complete the error analysis exercises.

---

### Part 1: Program Specifications (`StringAlgorithms.java`)

#### 1. `countVowels(String str)`
* Counts and returns the total number of vowels (`a`, `e`, `i`, `o`, `u`, uppercase or lowercase) in `str`.
* Extract each single character using `str.substring(i, i + 1)` and compare using `.equals(...)`.
* Example: `countVowels("Computer Science")` returns `6`.
* Example: `countVowels("RHYTHM")` returns `0`.

#### 2. `reverseString(String str)`
* Builds and returns a new `String` with the characters of `str` in reverse order.
* Do not attempt to mutate `str` directly.
* Example: `reverseString("Java")` returns `"avaJ"`.
* Example: `reverseString("racecar")` returns `"racecar"`.

#### 3. `countOccurrences(String text, String target)`
* Counts and returns how many times `target` appears in `text` (including overlapping occurrences).
* Precondition: `target.length() > 0`.
* Use a sliding window `text.substring(i, i + target.length())` with a safe loop upper bound so `StringIndexOutOfBoundsException` never occurs.
* Example: `countOccurrences("banana", "ana")` returns `2`.
* Example: `countOccurrences("hello", "z")` returns `0`.

#### 4. `removeAll(String text, String target)`
* Uses a `while` loop with `indexOf` and `substring` to return a new `String` with every occurrence of `target` removed from `text`.
* Precondition: `target.length() > 0`.
* Example: `removeAll("mississippi", "is")` returns `"mssippi"`.
* Example: `removeAll("a b c d", " ")` returns `"abcd"`.

---

### Part 2: Error Analysis & Code Tracing

Identify the bug in each snippet below and write the corrected line(s).

1. **Buggy Pair Counter:**
   ```java
   int pairs = 0;
   for (int i = 0; i < str.length(); i++) {
       if (str.substring(i, i + 1).equals(str.substring(i + 1, i + 2))) {
           pairs++;
       }
   }
   ```
   * **Issue:** _______________________________________________________
   * **Fix:** _________________________________________________________

2. **Buggy Character Filter:**
   ```java
   int count = 0;
   for (int i = 0; i < word.length(); i++) {
       if (word.substring(i, i + 1) == "e") {
           count++;
       }
   }
   ```
   * **Issue:** _______________________________________________________
   * **Fix:** _________________________________________________________

3. **Buggy Space Stripper:**
   ```java
   String temp = phrase;
   while (temp.indexOf(" ") != -1) {
       int idx = temp.indexOf(" ");
       String part1 = temp.substring(0, idx);
       String part2 = temp.substring(idx + 1);
   }
   ```
   * **Issue:** _______________________________________________________
   * **Fix:** _________________________________________________________

---

### Starter Template (`StringAlgorithms.java`)

```java
public class StringAlgorithms {

    public static int countVowels(String str) {
        // TODO: Traverse str with substring(i, i + 1) and .equals(...)
        return 0;
    }

    public static String reverseString(String str) {
        // TODO: Build a reversed String without mutating str
        return "";
    }

    public static int countOccurrences(String text, String target) {
        // TODO: Use a sliding window with safe upper loop bounds
        return 0;
    }

    public static String removeAll(String text, String target) {
        // TODO: Use a while loop with indexOf and substring
        return text;
    }

    public static void main(String[] args) {
        System.out.println("=== String Algorithms Verification Suite ===");
        System.out.println("countVowels(\"Computer Science\"): " + countVowels("Computer Science") + " [Expected: 6]");
        System.out.println("reverseString(\"Java\"): " + reverseString("Java") + " [Expected: avaJ]");
        System.out.println("countOccurrences(\"banana\", \"ana\"): " + countOccurrences("banana", "ana") + " [Expected: 2]");
        System.out.println("removeAll(\"mississippi\", \"is\"): " + removeAll("mississippi", "is") + " [Expected: mssippi]");
    }
}
```
