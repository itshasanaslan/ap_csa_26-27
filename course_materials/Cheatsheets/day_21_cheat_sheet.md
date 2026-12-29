# AP Computer Science A — Day 21 Quick Reference: Nested Iteration & Run-Time Analysis

## 1. How Nested Iteration Works (Topic 2.11)

**Nested iteration statements** are loops placed inside the body of another loop.  
**Core Rule:** For **every single iteration** of the outer loop, the inner loop must complete **all** of its iterations from start to finish before the outer loop advances to its next iteration.

```java
for (int row = 1; row <= 3; row++) {          // Outer loop: 3 iterations
    for (int col = 1; col <= 4; col++) {      // Inner loop: 4 iterations per outer step
        System.out.print("* ");
    }
    System.out.println();                     // Newline AFTER inner loop finishes
}
```
**Output:**
```text
* * * * 
* * * * 
* * * * 
```

---

## 2. Independent vs. Dependent Inner Loop Bounds

| Pattern Type | Inner Loop Bound | Execution Shape | Example |
| :--- | :--- | :--- | :--- |
| **Independent Bounds** | Inner loop bound is constant (does not use outer variable). | Rectangular grid (`rows × cols`) | `for (int c = 0; c < cols; c++)` |
| **Dependent Bounds** | Inner loop start or end depends on the outer loop variable. | Triangular / staircase pattern | `for (int k = 0; k < j; k++)` |

### Tracing a Dependent-Bound Pattern
```java
for (int j = 4; j > 0; j--) {
    for (int k = 0; k < j; k++) {
        System.out.print(k + " ");
    }
    System.out.println();
}
```
* `j = 4`: `k` runs `0, 1, 2, 3` → prints `0 1 2 3 `
* `j = 3`: `k` runs `0, 1, 2` → prints `0 1 2 `
* `j = 2`: `k` runs `0, 1` → prints `0 1 `
* `j = 1`: `k` runs `0` → prints `0 `

---

## 3. Nested `String` Traversal (No Arrays Required)

To compare every character in a `String` against all characters that follow it (such as checking for duplicate characters), start the inner loop at **`i + 1`** so a character is never compared with itself:

```java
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
```

---

## 4. Informal Run-Time Analysis & Execution Counts (Topic 2.12)

A **statement execution count** is the exact number of times a statement inside a loop executes. On the AP Exam, you calculate it informally by tracing and analyzing loop bounds.

### Formula 1: Independent Rectangular Loops
`Total inner executions = (outer iterations) × (inner iterations)`

```java
int j = 1;
while (j < 4) {                 // Runs for j = 1, 2, 3  -> 3 outer iterations
    for (int k = 0; k <= 4; k++) {  // Runs for k = 0..4 -> 5 inner iterations
        System.out.println("hello"); // Executes 3 * 5 = 15 times
    }
    j++;
}
```

### Formula 2: Dependent Triangular Loops
Sum the inner iterations for each outer value:
```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        count++; // Executes 1 + 2 + ... + n = n * (n + 1) / 2 times
    }
}
```
For `n = 5`, `count` executes `1 + 2 + 3 + 4 + 5 = 15` times.

---

## 5. Common Pitfalls & Exam Traps

| Pitfall | Cause | Fix |
| :--- | :--- | :--- |
| **Unreset inner `while` variable** | Declaring and initializing the inner `while` counter *before* the outer loop. | Initialize the inner loop counter **inside** the outer loop, right before the inner `while` starts. |
| **Misplaced `println()`** | Putting `System.out.println()` inside the inner loop instead of after it. | Place `System.out.println()` at the end of the **outer** loop body to end each row. |
| **Off-by-one execution counts** | Misreading `<` vs. `<=` (e.g., `k = 0; k <= 4` runs **5** times, not 4). | Count `upper - lower + 1` for `<=` bounds, or `upper - lower` for `<` bounds. |
| **Comparing `i` with itself** | Starting inner `String` loop at `j = 0` or `j = i` when checking duplicates. | Start inner loop at `j = i + 1` to avoid self-comparisons and redundant pairs. |
