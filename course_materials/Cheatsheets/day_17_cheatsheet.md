# AP Computer Science A — Day 16 Quick Reference: Standard Algorithms

## 1. Cumulative Accumulators & Running Averages

The accumulator pattern combines iteration with selection to aggregate numerical data.

```java
int sum = 0;
int count = 0;

for (int i = start; i <= end; i++) {
    if (i % 2 == 0) { // filter condition
        sum += i;
        count++;
    }
}
```

### The Integer Division Trap on Averages
When computing an average of integers, Java performs integer truncation if both operands are integers:
```java
// BUG: 15 / 4 evaluates to 3 before widening to 3.0!
double avgBug = sum / count; 

// CORRECT: Cast at least one operand to double before dividing
double avgCorrect = (double) sum / count; // 15.0 / 4 evaluates to 3.75
```
*Always guard against division by zero if `count` can be 0:*
```java
double avg = (count > 0) ? (double) sum / count : 0.0;
```

---

## 2. Min / Max Tracking Patterns

Tracking extreme values requires careful initialization. A classic error is initializing `max` or `min` to `0`.

### The Initialization Pitfall
```java
// BUG: Fails if all values processed in the loop are negative!
int max = 0; 
while (hasMoreValues) {
    int val = getNextValue();
    if (val > max) { max = val; }
}
// For a stream of negative values (-10, -5, -8), max incorrectly remains 0!
```

### Standard Pattern 1: Extreme Value Constants
Initialize using `Integer.MIN_VALUE` and `Integer.MAX_VALUE`:
```java
int max = Integer.MIN_VALUE; // lowest possible int (-2^31)
int min = Integer.MAX_VALUE; // highest possible int (2^31 - 1)

while (/* values available */) {
    int val = getNextValue();
    if (val > max) {
        max = val;
    }
    if (val < min) {
        min = val;
    }
}
```

### Standard Pattern 2: First-Value Seeding
Initialize to the very first item processed, ensuring the extremes belong to the actual dataset:
```java
int first = getFirstValue();
int max = first;
int min = first;

while (/* remaining values */) {
    int val = getNextValue();
    if (val > max) max = val;
    if (val < min) min = val;
}
```

---

## 3. Divisibility, Factors & Primality Testing

### Determining Factors
An integer `d` is a factor of `n` if and only if `n % d == 0`.

### Primality Testing Algorithm
A prime number is an integer strictly greater than 1 whose only positive factors are 1 and itself.

```java
public static boolean isPrime(int n) {
    // 0, 1, and negative integers are not prime
    if (n <= 1) {
        return false;
    }
    // Test possible factors from 2 up to the square root of n
    for (int d = 2; d * d <= n; d++) {
        if (n % d == 0) {
            return false; // Found a factor -> immediately composite
        }
    }
    return true; // No factor found -> prime
}
```

### The Overwrite Flag Trap
Never reset a flag in the `else` branch of a factor loop:
```java
// BROKEN: Resets isPrime every iteration!
boolean isPrime = true;
for (int d = 2; d < n; d++) {
    if (n % d == 0) {
        isPrime = false;
    } else {
        isPrime = true; // BUG: Overwrites earlier factor discovery!
    }
}
```

---

## 4. Digit Extraction & Analysis Review

| Operation | Java Syntax | Purpose / Example |
| :--- | :--- | :--- |
| **Isolate Rightmost Digit** | `int digit = n % 10;` | `2854 % 10` evaluates to `4` |
| **Remove Rightmost Digit** | `n /= 10;` | `2854 / 10` updates to `285` |
| **Digit Traversal** | `while (n > 0) { ... n /= 10; }` | Traverses right to left until 0 |
