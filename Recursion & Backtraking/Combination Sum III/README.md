# Combination Sum III

## Problem

Find all valid combinations of `k` numbers that sum up to `n`, using only numbers from `1` to `9`.

Each number can be used at most once in a combination.

The solution must return all possible valid combinations without duplicates.

## Example

**Input:**

```text
k = 3
n = 7
```

**Output:**

```text
[[1, 2, 4]]
```

**Explanation:**

The only combination of three distinct numbers from `1` to `9` that adds up to `7` is `[1, 2, 4]`.

**Input:**

```text
k = 3
n = 9
```

**Output:**

```text
[[1, 2, 6], [1, 3, 5], [2, 3, 4]]
```

**Explanation:**

Each combination contains exactly three numbers, and their sum is `9`.

## Approach

**Pattern: Backtracking + Pick/Not-Pick**

I used a recursive pick/not-pick approach to explore all possible combinations using numbers from `1` to `9`.

I maintain three important variables:

- `ind`: Represents the current number being considered, starting from `1`.
- `target`: Represents the remaining sum required to form a valid combination.
- `limit`: Represents how many more elements need to be selected to reach exactly `k` elements.

I also maintain a temporary list (`ds`) to store the current combination.

At every recursive call, I have two choices:

1. **Pick:** Include the current number in the combination, reduce the target by its value, decrease the limit by one, and move to the next number.
2. **Not Pick:** Exclude the current number and move to the next number without changing the target or limit.

After exploring the pick branch, I use backtracking to remove the selected element from `ds`.

### Base Cases and Pruning

I use two conditions to control recursion:

**1. Successful Base Case**

If `target == 0` and `limit == 0`, a valid combination has been found.

- Add a copy of `ds` to `ans`.
- Return from the current recursive call.

**2. Termination Conditions**

Stop recursion if:

- `limit == 0`: The required number of elements has already been selected.
- `ind > 9`: All available numbers have been considered.

Additionally, I check `ind <= target` before picking a number. Since all available numbers are positive, selecting a number greater than the remaining target cannot produce a valid combination.

## Algorithm

1. Create an empty `List<List<Integer>>` called `ans` to store valid combinations.
2. Call the recursive function with:
   - `ind = 1`
   - The original target `n`.
   - `limit = k`.
   - The answer list.
   - An empty temporary list (`ds`).
3. Inside the recursive function:
   - If `target == 0` and `limit == 0`:
     - Add a copy of `ds` to `ans`.
     - Return.
   - If `limit == 0` or `ind > 9`, terminate the current recursive call.
4. **Pick the current number:**
   - Check whether `ind <= target`.
   - Add `ind` to `ds`.
   - Recursively call the function with:
     - `ind + 1`
     - `target - ind`
     - `limit - 1`
   - Remove the last element from `ds` to backtrack.
5. **Not Pick the current number:**
   - Recursively call the function with:
     - `ind + 1`
     - The unchanged target.
     - The unchanged limit.
6. Continue exploring until all possible combinations have been considered.
7. Return `ans`.

## Why It Works

The pick/not-pick approach explores all possible subsets of numbers from `1` to `9`.

- Starting from `1` and incrementing `ind` ensures that numbers are considered in increasing order.
- Moving to `ind + 1` after picking ensures that each number can be selected only once.
- The `limit` variable ensures that exactly `k` numbers are selected.
- The `target` variable tracks the remaining sum required.
- Checking `target == 0 && limit == 0` ensures that a combination is accepted only when both the required sum and number of elements are satisfied.
- The `ind <= target` condition avoids selecting a number greater than the remaining target.
- Backtracking restores the temporary list after exploring the pick branch, ensuring that different recursive paths remain independent.

Since numbers are considered in increasing order and each number is used at most once, duplicate combinations are naturally avoided.

Therefore, the algorithm generates all valid combinations containing exactly `k` distinct numbers whose sum equals `n`.

## Complexity

Let `n` represent the target sum and `k` represent the required number of elements. The algorithm considers numbers from `1` to `9`, so the input search space is bounded by a constant of nine elements.

- **Time:** O(2^9) = O(1) with respect to variable input size.
  - Each number has two possible choices: pick or not pick.
  - Therefore, the maximum number of recursive paths is bounded by \(2^9\).
  - Copying valid combinations also has bounded cost because each combination contains at most 9 elements.

- **Space:** O(9) = O(1) auxiliary space.
  - The temporary list (`ds`) can contain at most 9 elements.
  - The recursion stack can reach a maximum depth of 10.

The output list requires additional space proportional to the number and size of valid combinations.

## Pattern

**Backtracking + Pick/Not-Pick + Constraint-Based Pruning**

Useful when working with:

- Generating combinations with a fixed number of elements.
- Problems involving a target sum.
- Problems where each number can be selected only once.
- Exploring inclusion and exclusion choices recursively.
- Pruning recursive branches using constraints.

## Key Learnings

- Pick/not-pick recursion can be used to generate combinations while exploring all possible choices.
- Maintaining a `limit` variable helps enforce a fixed combination size.
- Maintaining a `target` variable helps track the remaining sum.
- Moving to `ind + 1` after picking ensures that an element is not reused.
- A successful base case should check all required constraints, not just the target sum.
- Termination conditions and successful base cases serve different purposes.
- Pruning using `ind <= target` avoids unnecessary recursive calls.
- When the available number range is fixed, the recursion has a bounded search space.

## File Structure

```text
Combination Sum III/
├── Solution.java    # Implementation
└── README.md        # Explanation and complexity analysis
```
