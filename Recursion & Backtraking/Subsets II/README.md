# Subsets II

## Problem

Given an integer array `nums` that may contain duplicate elements, return all possible subsets (the power set).

The solution must not contain duplicate subsets.

Each element can either be included or excluded from a subset, and every possible unique subset must be generated.

## Example

**Input:**

```text
nums = [1, 2, 2]
```

**Output:**

```text
[[], [1], [1,2], [1,2,2], [2], [2,2]]
```

**Explanation:**

The input array contains duplicate elements (`2` appears twice).

All possible subsets are generated, but duplicate subsets are included only once.

## Approach

**Pattern: Backtracking + Pick/Not-Pick + Duplicate Skipping**

I used a recursive pick/not-pick approach to generate all possible subsets.

First, I sorted the input array using `Arrays.sort(nums)`. Sorting places duplicate elements next to each other, making it easier to identify and skip duplicate choices.

At every recursive call, I have two choices:

1. **Pick:** Include the current element in the subset, move to the next index, and continue exploring.
2. **Not Pick:** Exclude the current element and skip all its consecutive duplicates before making the next recursive call.

I maintain a temporary list (`ds`) to store the current subset.

After exploring the pick branch, I remove the last selected element using backtracking so that the not-pick branch starts with the previous subset state.

Unlike Combination Sum II, there is no target condition here. Every possible subset is a valid answer.

When `ind == arr.length`, all elements have been processed, so I add a copy of the current subset to the answer list.

### Handling Duplicates

Since the array is sorted, duplicate elements are adjacent.

When choosing not to pick the current element, I use a `while` loop to skip all consecutive occurrences of that value.

This prevents generating identical subsets through different recursion paths.

When choosing to pick an element, I move only to `ind + 1`, allowing another occurrence of the same value to be selected.

This ensures that subsets containing multiple occurrences of a duplicate element are still generated.

## Algorithm

1. Create an empty `List<List<Integer>>` called `ans` to store all unique subsets.
2. Sort the input array using `Arrays.sort(nums)`.
3. Call the recursive function with:
   - `ind = 0`
   - The sorted input array.
   - The answer list.
   - An empty temporary list (`ds`).
4. Inside the recursive function:
   - If `ind == arr.length`:
     - Add a copy of `ds` to `ans`.
     - Return.
5. **Pick the current element:**
   - Add `arr[ind]` to `ds`.
   - Recursively call the function with `ind + 1`.
   - Remove the last element from `ds` to backtrack.
6. **Not Pick the current element:**
   - Initialize `next = ind + 1`.
   - Use a `while` loop to skip all consecutive elements equal to `arr[ind]`.
   - Recursively call the function with `next`, keeping `ds` unchanged.
7. Return `ans` after all recursive possibilities have been explored.

## Why It Works

The pick/not-pick approach explores the possible subsets of the input array.

- Sorting places duplicate elements next to each other, making duplicate detection easier.
- Picking an element and moving to `ind + 1` allows each array occurrence to be selected at most once.
- Skipping consecutive duplicates in the not-pick branch prevents generating identical subsets through different recursion paths.
- The base case ensures that every completed subset is added to the answer list.
- Backtracking restores the temporary list after exploring the pick branch, ensuring that the next branch starts with the correct subset.

Duplicate elements are not always skipped. They can still be picked individually when needed to generate subsets containing multiple occurrences of the same value.

Therefore, the algorithm generates every possible unique subset without including duplicates.

## Complexity

Let `n` be the number of elements in the input array.

- **Time:** O(n log n + n × 2^n) in the worst case.
  - Sorting the input array takes O(n log n).
  - The recursive algorithm has an exponential worst-case search space.
  - Copying each generated subset into the answer list takes up to O(n).
  - Duplicate skipping reduces unnecessary recursive branches.

- **Space:** O(n) auxiliary space.
  - The temporary list (`ds`) can contain at most `n` elements.
  - The recursion stack can reach a depth of `n`.
  - Sorting is typically in-place for Java primitive arrays.

The output list requires additional space proportional to the total number of elements across all generated subsets.

## Pattern

**Backtracking + Pick/Not-Pick + Duplicate Skipping**

Useful when working with:

- Generating all possible subsets (power set).
- Problems involving duplicate elements in an array.
- Generating unique subsets without using an additional HashSet.
- Exploring inclusion and exclusion choices using recursion.
- Avoiding duplicate recursive paths through sorting.

## Key Learnings

- Sorting an array makes duplicate detection easier because equal elements become adjacent.
- Pick/not-pick recursion can generate all possible subsets.
- Skipping consecutive duplicates in the not-pick branch prevents generating duplicate subsets.
- Moving to `ind + 1` after picking ensures that each array occurrence is used at most once.
- Duplicate values should not always be skipped because multiple occurrences may be required in a valid subset.
- Backtracking restores the temporary data structure after exploring each recursive branch.
- Unlike Combination Sum II, there is no target condition; every completed subset is a valid answer.
- The number of unique subsets can still be exponential in the worst case.

## File Structure

```text
Subsets II/
├── Solution.java    # Implementation
└── README.md        # Explanation and complexity analysis
```
