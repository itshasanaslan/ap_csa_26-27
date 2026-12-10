# AP Computer Science A — Day 18 Quick Reference: String Algorithms

## 1. String Methods & Immutability

`String` objects in Java are **immutable**—once created, their characters cannot be modified. Calling any `String` method returns a new value without altering the original `String`.

| Method Signature | Return Value / Behavior |
| :--- | :--- |
| `int length()` | Returns the total number of characters (valid indices are `0` to `length() - 1`). |
| `String substring(int from, int to)` | Returns characters from index `from` up to `to - 1` (excludes `to`). |
| `String substring(int from)` | Returns `substring(from, length())` (from `from` to the end). |
| `int indexOf(String str)` | Returns the starting index of the first occurrence of `str`, or `-1` if not found. |
| `boolean equals(Object other)` | Returns `true` if `this` has the exact same sequence of characters as `other`. |

---

## 2. Single-Character Traversal & Bounds Safety

Because `char` and `charAt()` are outside the AP Java subset, single characters are extracted as 1-character `String` objects using `substring(i, i + 1)`:

```java
for (int i = 0; i < str.length(); i++) {
    String ch = str.substring(i, i + 1);
    if (ch.equals("a")) {
        count++;
    }
}
```

### Avoiding `StringIndexOutOfBoundsException`
* **Single-character loop:** Always use `i < str.length()`. Using `i <= str.length()` throws a `StringIndexOutOfBoundsException` on the final iteration because `i + 1` exceeds `str.length()`.
* **Multi-character window (length `k`):** When calling `str.substring(i, i + k)`, stop at `i <= str.length() - k` (or `i < str.length() - k + 1`):
```java
// Checking 2-character pairs safely
for (int i = 0; i <= str.length() - 2; i++) {
    String pair = str.substring(i, i + 2);
    if (pair.equals("ab")) {
        count++;
    }
}
```

---

## 3. Core String Algorithms

### Pattern A: Counting Substrings with a Property
Use `substring` to isolate each window and `.equals()` to test the condition:
```java
public static int countVowels(String str) {
    int count = 0;
    for (int i = 0; i < str.length(); i++) {
        String ch = str.substring(i, i + 1);
        if (ch.equals("a") || ch.equals("e") || ch.equals("i")
                || ch.equals("o") || ch.equals("u")) {
            count++;
        }
    }
    return count;
}
```

### Pattern B: Reversing a String
Build a new `String` starting from `""`:

**Approach 1: Forward Loop (Prepending)**
```java
String reversed = "";
for (int i = 0; i < str.length(); i++) {
    reversed = str.substring(i, i + 1) + reversed;
}
```

**Approach 2: Backward Loop (Appending)**
```java
String reversed = "";
for (int i = str.length() - 1; i >= 0; i--) {
    reversed += str.substring(i, i + 1);
}
```

### Pattern C: Removing Substrings with `while` and `indexOf`
Use a `while` loop when the number of matches is unknown. Always reassign the working `String` inside the loop so `indexOf` advances toward `-1`:
```java
public static String removeAll(String text, String target) {
    String result = text;
    int idx = result.indexOf(target);
    while (idx != -1) {
        result = result.substring(0, idx) + result.substring(idx + target.length());
        idx = result.indexOf(target);
    }
    return result;
}
```

---

## 4. Common Pitfalls

| Pitfall | Cause | Fix |
| :--- | :--- | :--- |
| **`==` instead of `.equals()`** | `substring()` creates a new `String` object; `==` compares memory addresses, not text. | Always use `.equals(...)` for `String` content comparison. |
| **Bounds Crash** | Loop condition `i <= str.length()` or `i < str.length()` with `substring(i, i + 2)`. | Use `i < str.length()` for 1-char, `i <= str.length() - k` for `k`-char windows. |
| **Infinite `indexOf` Loop** | Calling `indexOf` in `while (str.indexOf(" ") != -1)` without updating `str`. | Reassign `str` by slicing out the matched substring each iteration. |
