# AP Computer Science A — Day 13 Quick Reference: while Loops & Iteration

## 1. Anatomy of a while Loop

A `while` loop repeatedly executes a block of statements as long as its Boolean continuation condition remains `true`.

```java
int count = 1;        // 1. Initialization
while (count <= 5) {  // 2. Condition Check
    System.out.print(count + " ");
    count++;          // 3. Update (Step)
}
// Output: 1 2 3 4 5
```

### The Three Critical Components of a Loop Control Variable (LCV)
1. **Initialization:** The LCV must be declared and initialized before the loop begins.
2. **Evaluation:** The Boolean condition tests the LCV at the beginning of each iteration. If the condition is initially `false`, the loop executes **0 times** (pre-test behavior).
3. **Update:** The LCV must be modified inside the loop body so the condition eventually becomes `false`.

---

## 2. Common Iteration Traps

### Trap 1: The Infinite Loop
If the LCV is never updated or moves away from the termination boundary, the loop executes indefinitely.
```java
// BUG 1: Missing update
int x = 1;
while (x <= 5) {
    System.out.print(x + " ");
    // x is never updated -> prints 1 endlessly!
}

// BUG 2: Updating in the wrong direction
int y = 5;
while (y > 0) {
    System.out.print(y + " ");
    y++; // y grows larger -> condition y > 0 is always true!
}
```

### Trap 2: Off-By-One Errors
Off-by-one errors occur when loop boundaries are improperly specified (`<` vs `<=`, or starting at `0` vs `1`).

| Loop Header | Values of `i` Output | Total Iterations | Notes |
| :--- | :--- | :---: | :--- |
| `int i = 0; while (i < 5)` | `0, 1, 2, 3, 4` | 5 | Standard zero-indexed loop |
| `int i = 0; while (i <= 5)` | `0, 1, 2, 3, 4, 5` | 6 | Executes 6 times |
| `int i = 1; while (i < 5)` | `1, 2, 3, 4` | 4 | Stops before 5 |
| `int i = 1; while (i <= 5)` | `1, 2, 3, 4, 5` | 5 | Standard 1-to-N counting loop |

### Trap 3: The Premature Semicolon
Placing a semicolon immediately after the `while` header binds the loop to an empty statement, creating an infinite loop:
```java
int k = 1;
while (k <= 5); // Empty loop body executes endlessly because k is never incremented!
{
    System.out.println(k);
    k++;
}
```

---

## 3. Systematic Tracing with State Tables

Tracing tables track variable values across each iteration. This is the single most reliable method for analyzing loop behavior.

### Tracing Example
```java
int num = 12;
int sum = 0;
while (num > 0) {
    sum += num % 10;
    num /= 10;
}
```

| Iteration | `num` (start) | `num > 0` | `num % 10` | `sum` (updated) | `num /= 10` (updated) |
| :---: | :---: | :---: | :---: | :---: | :---: |
| 1 | 12 | `true` | 2 | 2 | 1 |
| 2 | 1 | `true` | 1 | 3 | 0 |
| Terminate | 0 | `false` | — | **3** | **0** |

**Final values upon termination:** `sum = 3`, `num = 0`. Total iterations: **2**.

---

## 4. Common while Loop Algorithms

### Pattern A: Digit Processing (Extraction)
* `n % 10` isolates the rightmost digit.
* `n /= 10` removes the rightmost digit.
```java
int n = 4567;
while (n > 0) {
    int digit = n % 10;
    System.out.println(digit);
    n /= 10;
}
// Outputs: 7, then 6, then 5, then 4
```

### Pattern B: Accumulator (Sum / Product)
```java
int count = 1;
int product = 1;
while (count <= 4) {
    product *= count;
    count++;
}
// product = 1 * 2 * 3 * 4 = 24
```

### Pattern C: Sentinel-Controlled Loop
Continues processing until a specific sentinel value is encountered:
```java
int value = 16;
while (value != 1) {
    if (value % 2 == 0) {
        value /= 2;
    } else {
        value = value * 3 + 1;
    }
}
```
