/*
Combination Sum II
Medium
Array
Backtracking
Recursion

Problem
You are given a collection of candidate numbers candidates and a target number target.

Find all unique combinations where the chosen numbers sum to target.

Important rules:
1. Each number can be used only once.
2. The array may contain duplicate numbers.
3. The answer must not contain duplicate combinations.
Example 1
Input:
candidates = [10,1,2,7,6,1,5]
target = 8

Output:
[
  [1,1,6],
  [1,2,5],
  [1,7],
  [2,6]
]


Example 2
Input:
candidates = [2,5,2,1,2]
target = 5

Output:
[
  [1,2,2],
  [5]
]


Constraints
- 1 <= candidates.length <= 100
- 1 <= candidates[i] <= 50
- 1 <= target <= 30
Your task
Write a complete Java program using Backtracking and Recursion.

Hints:
- First, sort the array.
- Use i + 1 in the recursive call because each number can be used only once.
- Skip duplicate elements using:
if (i > index && candidates[i] == candidates[i - 1]) {
    continue;
}
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumII {

    public static List<List<Integer>> combinationSum2(
            int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        // Sort the array
        Arrays.sort(candidates);

        List<Integer> current = new ArrayList<>();

        backtrack(candidates, target, 0, current, result);

        return result;
    }

    public static void backtrack(
            int[] candidates,
            int target,
            int index,
            List<Integer> current,
            List<List<Integer>> result) {

        // Target reached
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            // Skip duplicate elements at the same level
            if (i > index &&
                    candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Since array is sorted, no need to continue
            if (candidates[i] > target) {
                break;
            }

            // Choose
            current.add(candidates[i]);

            // Explore: i + 1 means use each element once
            backtrack(
                candidates,
                target - candidates[i],
                i + 1,
                current,
                result
            );

            // Backtrack
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] candidates = {10, 1, 2, 7, 6, 1, 5};

        int target = 8;

        List<List<Integer>> result =
                combinationSum2(candidates, target);

        System.out.println("Candidates: "
                + Arrays.toString(candidates));

        System.out.println("Target: " + target);

        System.out.println("Unique combinations:");

        for (List<Integer> combination : result) {
            System.out.println(combination);
        }
    }
}

