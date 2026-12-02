# 439. Sort an Array of 0s and 1s

## Problem Statement

Given an array consisting only of `0s` and `1s`, write a function to sort the array so that all `0s` are placed before all `1s`.

The goal is to solve this problem efficiently using optimal time and space complexity.

### Example 1

**Input:**
```text
n = 6
arr = [0, 1, 0, 1, 0, 1]
```

**Output:**
```text
[0, 0, 0, 1, 1, 1]
```

### Example 2

**Input:**
```text
n = 8
arr = [1, 1, 0, 1, 0, 0, 1, 0]
```

**Output:**
```text
[0, 0, 0, 0, 1, 1, 1, 1]
```

---

## Approach: Two Pointer Technique

We use two pointers:

- `i` → Starts from the beginning of the array.
- `j` → Starts from the end of the array.

### Logic

1. Initialize `i = 0` and `j = n - 1`.
2. Run a loop while `i < j`.
3. If `nums[i] == 1` and `nums[j] == 0`, swap both elements.
4. If `nums[i] == 0`, increment `i`.
5. If `nums[j] == 1`, decrement `j`.
6. Continue until both pointers meet or cross.

This ensures that all zeros move to the left and all ones move to the right.

---

## Java Solution

```java
class Solution {
    public int[] sortArray(int[] nums) {

        int n = nums.length;

        int i = 0;
        int j = n - 1;

        while (i < j) {

            if (nums[i] == 1 && nums[j] == 0) {
                // Swap
                nums[i] = 0;
                nums[j] = 1;
            }

            if (nums[i] == 0) {
                // Move left pointer forward
                i++;
            }

            if (nums[j] == 1) {
                // Move right pointer backward
                j--;
            }
        }

        return nums;
    }
}
```

---

## Dry Run (Step-by-Step Explanation)

**Input:**
```text
nums = [0, 1, 0, 1, 0, 1]
```

**Initial values:**
```text
i = 0
j = 5
```

### Step 1

```text
[0, 1, 0, 1, 0, 1]
 ↑              ↑
 i              j
```

- `nums[i] = 0`
- `nums[j] = 1`
- No swap required.
- Since left element is `0`, increment `i`.
- Since right element is `1`, decrement `j`.

Now:
```text
i = 1
j = 4
```

### Step 2

```text
[0, 1, 0, 1, 0, 1]
    ↑        ↑
    i        j
```

- `nums[i] = 1`
- `nums[j] = 0`
- Both conditions are satisfied for swapping.

**Swap:**
```text
nums[i] = 0;
nums[j] = 1;
```

Array becomes:
```text
[0, 0, 0, 1, 1, 1]
```

Now:
- `nums[i] = 0` → increment `i`.
- `nums[j] = 1` → decrement `j`.

```text
i = 2
j = 3
```

### Step 3

```text
[0, 0, 0, 1, 1, 1]
       ↑  ↑
       i  j
```

- `nums[i] = 0` → increment `i`.
- `nums[j] = 1` → decrement `j`.

Now:
```text
i = 3
j = 2
```

Since `i > j`, the loop terminates.

### Final Output

```text
[0, 0, 0, 1, 1, 1]
```

---

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time Complexity | O(n) | Each pointer moves through the array at most once. |
| Space Complexity | O(1) | Sorting is performed in the original array without extra space. |

---

## Important Concepts

- Two Pointer Technique
- Array Traversal
- Conditional Statements
- Swapping Elements
- In-place Sorting

## Why Two Pointers?

Instead of using a sorting algorithm such as Bubble Sort or Arrays.sort(), we use two pointers to place zeros on the left and ones on the right.

This gives us:

- Linear time complexity: O(n)
- Constant extra space: O(1)
- In-place modification of the array

---

## Key Learning

The important observation is:

- If the left element is already `0`, it is in the correct position.
- If the right element is already `1`, it is in the correct position.
- If the left element is `1` and the right element is `0`, swap them.

**Pattern:** Two Pointers (Opposite Direction)

**Difficulty:** Easy

**Language:** Java

**Topic:** Arrays

**Practice:** TCS NQT / DSA / Coding Interviews
