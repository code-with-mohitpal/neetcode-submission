# Find Peak Index in a Mountain Array

**Topic:** Binary Search  
**Difficulty:** Medium  
**Platform:** LeetCode 852

## 1. Problem Statement

A mountain array is an array that:

1. Contains at least 3 elements.
2. Has an increasing sequence followed by a decreasing sequence.
3. Contains a peak element that is greater than its neighbouring elements.

Given a mountain array `arr`, find and return the index of the peak element.

### Example 1

**Input:**
```java
arr = [0, 2, 4, 6, 3, 1]
```

**Output:**
```java
3
```

**Explanation:**

The peak element is `6`, which is present at index `3`.

### Example 2

**Input:**
```java
arr = [0, 5, 10, 7, 3]
```

**Output:**
```java
2
```

**Explanation:**

The peak element is `10`, which is present at index `2`.

---

## 2. Approach – Binary Search

We use Binary Search to find the peak element efficiently.

Initialize three variables:

- `s = 0` – Starting index.
- `e = n - 1` – Ending index.
- `ans = -1` – Stores the possible peak index.

### Conditions

**Condition 1: Increasing side**

```java
if (arr[mid] < arr[mid + 1]) {
    s = mid + 1;
}
```

If the current element is smaller than the next element, move to the right side.

**Condition 2: Peak or decreasing side**

```java
else {
    ans = mid;
    e = mid - 1;
}
```

Store the possible peak index and search on the left side.

### Mid Formula

```java
mid = s + (e - s) / 2;
```

---

## 3. Java Solution

```java
class Solution {
    public int peakIndexInMountainArray(int[] arr) {

        int n = arr.length;
        int s = 0;
        int e = n - 1;
        int ans = -1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (arr[mid] < arr[mid + 1]) {

                // Move to right side
                s = mid + 1;
            }
            else {

                // Store possible peak
                ans = mid;

                // Move to left side
                e = mid - 1;
            }
        }

        return ans;
    }
}
```

---

## 4. Dry Run

**Input:**
```java
arr = [0, 2, 4, 6, 3, 1]
```

| Iteration | s | e | mid | arr[mid] | Action |
|---|---:|---:|---:|---:|---|
| 1 | 0 | 5 | 2 | 4 | Move Right |
| 2 | 3 | 5 | 4 | 3 | Store ans, Move Left |
| 3 | 3 | 3 | 3 | 6 | Store ans, Move Left |

**Final Answer:**
```java
3
```

Peak element = `6`

---

## 5. Complexity Analysis

| Complexity | Value |
|---|---|
| Time Complexity | O(log n) |
| Space Complexity | O(1) |

**Why O(log n)?**

Binary Search reduces the search space by approximately half in every iteration.

---

## 6. Key Learnings

- Understanding Binary Search on Mountain Arrays.
- Using `start`, `end`, and `mid`.
- Identifying increasing and decreasing portions.
- Finding the peak element efficiently.
- Using the safe mid formula.

### Important Formula

```java
mid = s + (e - s) / 2;
```

**Conclusion:** Binary Search helps find the peak index in O(log n) time without traversing the entire array.
