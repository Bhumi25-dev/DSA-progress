# Palindrome Partitioning

## Problem

Given a string `s`, partition it such that every substring in the partition is a palindrome.

Return all possible palindrome partitionings of the given string.

A palindrome is a string that reads the same forward and backward.

## Example

**Input:**

```text
s = "aab"
```

**Output:**

```text
[["a","a","b"], ["aa","b"]]
```

**Explanation:**

There are two possible partitions in which every substring is a palindrome:

- `["a", "a", "b"]`
- `["aa", "b"]`

The partition `["aab"]` is invalid because `"aab"` is not a palindrome.

## Approach

**Pattern: Backtracking + Recursive Partitioning + Palindrome Checking**

I used a recursive backtracking approach to explore all possible ways of partitioning the given string into palindromic substrings.

I maintain two important variables:

- `start`: Represents the starting index of the substring currently being considered.
- `ds`: A temporary list that stores the palindromic substrings selected for the current partition.

At every recursive call, I use a `for` loop to explore all possible ending indices (`end`) starting from `start`.

For every possible substring:

1. Check whether the substring from `start` to `end` is a palindrome using the `isPalindrome()` helper function.
2. If it is a palindrome:
   - Add the substring to `ds` using `s.substring(start, end + 1)`.
   - Recursively call the function with `end + 1` as the new starting index.
   - Remove the last selected substring from `ds` after the recursive call to backtrack.

The recursion continues until `start == s.length()`, which indicates that the entire string has been partitioned.

At this point, I add a copy of `ds` to the answer list.

### Palindrome Checking

I implemented a separate `isPalindrome()` helper function using the two-pointer approach.

- Initialize two pointers: `start` and `end`.
- Compare the characters at both pointers.
- If they are different, return `false`.
- Otherwise, move the left pointer forward and the right pointer backward.
- Continue until the pointers meet or cross each other.

If all corresponding characters match, the substring is a palindrome.

## Algorithm

1. Create an empty `List<List<String>>` called `ans` to store all valid partitions.
2. Call the recursive function with:
   - `start = 0`
   - The input string `s`.
   - The answer list.
   - An empty temporary list (`ds`).
3. Inside the recursive function:
   - If `start == s.length()`:
     - Add a copy of `ds` to `ans`.
     - Return.
4. Iterate through all possible ending indices using a `for` loop:
   - Initialize `end = start`.
   - Continue while `end < s.length()`.
5. For every substring from `start` to `end`:
   - Check whether it is a palindrome using `isPalindrome()`.
6. If the substring is a palindrome:
   - Add `s.substring(start, end + 1)` to `ds`.
   - Recursively call the function with `end + 1` as the new starting index.
   - Remove the last element from `ds` to backtrack.
7. Continue exploring all possible palindromic partitions.
8. Return `ans` after all recursive possibilities have been explored.

### Palindrome Checking Algorithm

1. Initialize two pointers at the beginning and end of the current substring.
2. Compare the characters at both pointers.
3. If they are different, return `false`.
4. Otherwise:
   - Increment the left pointer.
   - Decrement the right pointer.
5. Repeat until the pointers meet or cross.
6. Return `true` if all character comparisons match.

## Why It Works

The recursive approach explores every possible way of partitioning the string.

- The `for` loop considers every possible ending position for the current substring.
- The `isPalindrome()` function ensures that only palindromic substrings are selected.
- Moving to `end + 1` ensures that the next recursive call starts immediately after the selected substring, preventing overlapping or repeated character selection.
- Backtracking removes the previously selected substring so that other partitioning possibilities can be explored independently.
- The base case `start == s.length()` ensures that only partitions covering the entire input string are added to the answer.

Since every possible ending position is explored and only palindromic substrings are selected, the algorithm generates all valid palindrome partitions.

## Complexity

Let `n` be the length of the input string.

- **Time:** O(n × 2^n × n) in the worst case.
  - There are O(2^n) possible ways to partition a string.
  - Checking whether a substring is a palindrome takes O(n) in the worst case.
  - Creating substring objects and copying partitions also requires additional work.
  - Therefore, the overall worst-case time complexity is O(n² × 2^n).

- **Space:** O(n) auxiliary space, excluding the output.
  - The temporary list (`ds`) can contain at most `n` substrings.
  - The recursion stack can reach a depth of `n`.
  - The palindrome-checking function uses O(1) auxiliary space.

The output list requires additional space proportional to the total number of generated partitions and their contents.

## Pattern

**Backtracking + Recursive Partitioning + Two Pointers**

Useful when working with:

- Partitioning strings into valid substrings.
- Problems involving palindrome checking.
- Exploring all possible ways to divide a string.
- Problems where every partition must satisfy a given condition.
- Generating all valid combinations of substrings.

## Key Learnings

- Recursive partitioning is useful when a problem requires dividing a string into multiple valid substrings.
- A `for` loop inside recursion allows exploration of different possible ending positions.
- The `substring(start, end + 1)` method uses an exclusive ending index.
- Two pointers provide an efficient way to check whether a substring is a palindrome.
- Backtracking allows different partitioning possibilities to be explored without affecting one another.
- The base case should ensure that the entire string has been processed before storing a partition.
- Not every possible substring needs to be selected; only substrings satisfying the palindrome condition are explored.
- The number of possible partitions can grow exponentially with the length of the input string.

## File Structure

```text
Palindrome Partitioning/
├── Solution.java    # Implementation
└── README.md        # Explanation and complexity analysis
```
