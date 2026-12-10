# Combination Sum II

## Problem

Given a collection of candidate numbers (`candidates`) and a target number (`target`), find all unique combinations in `candidates` where the chosen numbers sum to `target`.

Each number in `candidates` may be used **at most once** in a combination.

The solution must not contain duplicate combinations, even if the input array contains duplicate elements.

## Example

**Input:**

```text
candidates = [10, 1, 2, 7, 6, 1, 5]
target = 8
```

**Output:**

```text
[[1,1,6], [1,2,5], [1,7], [2,6]]
```

**Explanation:**

The unique combinations whose elements sum to `8` are `[1,1,6]`, `[1,2,5]`, `[1,7]`, and `[2,6]`.

Each occurrence of an element can be used only once.

## Approach

**Pattern: Backtracking + Pick/Not-Pick + Duplicate Skipping**

I used a recursive pick/not-pick approach to explore all possible combinations.

First, I sorted the input array using `Arrays.sort(candidates)`. Sorting places duplicate elements next to each other, making it easier to identify and skip duplicate choices.

At every recursive call, I have two choices:

1. **Pick:** Include the current element in the combination, reduce the target by its value, and move to the next index.
2. **Not Pick:** Exclude the current element and move to the next distinct element, skipping all consecutive duplicates.

I maintain a temporary list (`ds`) to store the current combination and use backtracking to remove the previously selected element after exploring the pick branch.

When the target becomes `0`, I have found a valid combination. I add a copy of `ds` to the answer list.

### Handling Duplicates

Initially, I used `ans.contains()` to check whether a combination already existed before adding it to the answer.

However, this approach generated duplicate combinations and checked for their existence repeatedly, resulting in TLE.

To optimize this, I used the fact that the array is sorted.

When I choose **not to pick** an element, I skip all its consecutive duplicates using a `while` loop.

This prevents generating the same combination through different recursion paths.

When I choose **to pick** an element, I move only to the next index (`ind + 1`), allowing another occurrence of the same value to be selected.

This ensures that duplicate values can still appear in a valid combination when they represent different occurrences in the input array.

## Algorithm

1. Create an empty `List<List<Integer>>` called `ans` to store the unique combinations.
2. Sort the input array using `Arrays.sort(candidates)`.
3. Call the recursive function with:
   - `ind = 0`
   - The sorted input array.
   - The original target.
   - The answer list.
   - An empty temporary list (`ds`).
4. Inside the recursive function:
   - If `target == 0`:
     - Add a copy of `ds` to `ans`.
     - Return.
   - If `ind == arr.length`, return because there are no more elements to process.
5. **Pick the current element:**
   - Check whether `arr[ind] <= target`.
   - Add `arr[ind]` to `ds`.
   - Recursively call the function with:
     - `ind + 1`
     - `target - arr[ind]`
   - Remove the last element from `ds` to backtrack.
6. **Not Pick the current element:**
   - Initialize `next = ind + 1`.
   - Use a `while` loop to skip all consecutive elements equal to `arr[ind]`.
   - Recursively call the function with:
     - `next`
     - The unchanged target.
7. Return `ans` after all recursive possibilities have been explored.

## Why It Works

The pick/not-pick approach explores the possible subsets of the input array.

- Sorting the array places duplicate values next to each other, allowing efficient duplicate detection.
- Moving to `ind + 1` after picking ensures that each array occurrence is used at most once.
- Skipping consecutive duplicates in the not-pick branch prevents generating identical combinations through different recursion paths.
- The target reaching `0` indicates that a valid combination has been found.
- Backtracking restores the temporary list after every recursive branch, ensuring that choices from one branch do not affect another.

The important distinction is that duplicate values are not always skipped. They can still be picked individually when needed to form a valid combination.

Therefore, the algorithm generates valid combinations without generating duplicate results.

## Complexity

Let `n` be the number of elements in the input array.

- **Time:** O(n log n + n × 2^n) in the worst case.
  - Sorting the input array takes O(n log n).
  - The recursive pick/not-pick approach has an exponential worst-case search space.
  - Copying valid combinations into the answer list can take up to O(n) per combination.
  - Duplicate skipping reduces unnecessary recursive branches but does not eliminate the exponential worst-case complexity.

- **Space:** O(n) auxiliary space.
  - The temporary list (`ds`) can store at most `n` elements.
  - The recursion stack can reach a depth of `n`.
  - Sorting is typically in-place for Java primitive arrays.

The output list requires additional space proportional to the number and size of the valid combinations.

## Pattern

**Backtracking + Pick/Not-Pick + Duplicate Skipping**

Useful when working with:

- Generating unique subsets or combinations.
- Problems where each array element can be selected only once.
- Input arrays containing duplicate elements.
- Avoiding duplicate recursive paths using sorting.
- Exploring choices using recursion and backtracking.

## Key Learnings

- Sorting an array makes duplicate detection easier because equal elements become adjacent.
- Pick/not-pick recursion can be optimized by skipping duplicate elements in the not-pick branch.
- `ind + 1` after picking ensures that the same array occurrence is not reused.
- Duplicate values should not always be skipped because multiple occurrences may be required in a valid combination.
- Checking `ans.contains()` can be expensive when the number of generated combinations is large.
- Backtracking requires restoring the temporary data structure after exploring each recursive branch.
- A nested recursive structure does not necessarily have polynomial time complexity; the number of possible subsets can still be exponential.

## File Structure

```text
Combination Sum II/
├── Solution.java    # Implementation
└── README.md        # Explanation and complexity analysis
```
