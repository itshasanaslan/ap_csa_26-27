# AP Computer Science A — Day 14 Quick Reference: for Loops & Definite Iteration

## 1. Anatomy of a for Loop

A `for` loop consolidates the three loop control actions into a single header statement. It is the preferred structure when the number of iterations is known before execution.

```java
for (int i = 0; i < 5; i++) {
    System.out.print(i + " ");
}
// Output: 0 1 2 3 4
```

### The Three Header Expressions
1. **Initialization:** `int i = 0` declares and initializes the loop control variable (LCV). Executes **exactly once** when the loop begins.
2. **Boolean Condition:** `i < 5` is evaluated **before** each iteration. If `true`, the body executes. If `false`, the loop terminates immediately.
3. **Update:** `i++` executes **after** each execution of the loop body, immediately prior to the next condition evaluation.

---

## 2. The 4-Step Execution Cycle

Understanding the exact sequence of execution prevents common tracing errors on AP exam questions:

```text
       [1. Initialization] (Executes ONCE)
               │
               ▼
       [2. Boolean Test] ◄───────────────┐
         /          \                    │
  (true)/            \(false)            │
       ▼              ▼                  │
[3. Loop Body]   [Exit Loop]      [4. Update]
       │                                 ▲
       └─────────────────────────────────┘
```

1. **Step 1:** Initialize LCV (`int i = 0`).
2. **Step 2:** Test continuation condition (`i < 5`). If `false`, terminate immediately.
3. **Step 3:** Execute all statements inside the loop body `{ ... }`.
4. **Step 4:** Execute the update statement (`i++`).
5. **Step 5:** Return to Step 2 and repeat until the condition evaluates to `false`.

---

## 3. Scope of the Loop Control Variable

A variable declared inside the `for` loop header is **local to the loop block**. It ceases to exist once the loop terminates.

```java
// HEADER DECLARATION: Local Scope
for (int k = 1; k <= 3; k++) {
    System.out.print(k + " ");
}
System.out.println(k); // COMPILATION ERROR: cannot find symbol variable k

// PRE-LOOP DECLARATION: Enclosing Scope
int k;
for (k = 1; k <= 3; k++) {
    System.out.print(k + " ");
}
System.out.println(k); // VALID: prints 4 (the value that terminated the loop)
```

---

## 4. for vs. while Structural Equivalence

Every `for` loop can be rewritten as an equivalent `while` loop, and vice versa:

| `for` Loop Implementation | Equivalent `while` Loop Implementation |
| :--- | :--- |
| ```java<br>for (int i = 1; i <= n; i++) {<br>    sum += i;<br>}<br>``` | ```java<br>int i = 1;<br>while (i <= n) {<br>    sum += i;<br>    i++;<br>}<br>``` |

> **Key Distinction:** In the `for` loop, `i` is discarded upon exit. In the `while` loop, `i` remains accessible in the outer scope and holds the value `n + 1`.

---

## 5. Loop Variations & Boundary Conditions

### Counting Forward vs. Backward
```java
// Ascending by 1: 0 to 4 (5 iterations)
for (int i = 0; i < 5; i++) { ... }

// Ascending with step > 1: 2, 5, 8, 11, 14 (5 iterations)
for (int i = 2; i <= 15; i += 3) { ... }

// Descending: 10, 8, 6, 4, 2 (5 iterations)
for (int i = 10; i > 0; i -= 2) { ... }
```

### Boundary Comparison Table
| Header Structure | Sequence Generated | Total Iterations | Notes |
| :--- | :--- | :---: | :--- |
| `for (int i = 0; i < n; i++)` | `0, 1, ..., n - 1` | `n` | Standard zero-indexed range |
| `for (int i = 1; i <= n; i++)` | `1, 2, ..., n` | `n` | Standard one-indexed range |
| `for (int i = 0; i <= n; i++)` | `0, 1, ..., n` | `n + 1` | Off-by-one trap if `n` iterations expected |
| `for (int i = n; i > 0; i--)` | `n, n - 1, ..., 1` | `n` | Standard countdown |

---

## 6. Standard for Loop Algorithms

### Pattern A: Factorial / Product Accumulator
```java
int product = 1;
for (int i = 1; i <= n; i++) {
    product *= i;
}
```

### Pattern B: Factor / Divisor Counting
```java
int factorCount = 0;
for (int i = 1; i <= n; i++) {
    if (n % i == 0) {
        factorCount++;
    }
}
```

### Pattern C: Alternating Series Sum
```java
int sum = 0;
int sign = 1;
for (int i = 1; i <= n; i++) {
    sum += i * sign;
    sign = -sign; // Invert sign each iteration: 1, -1, 1, -1...
}
```
