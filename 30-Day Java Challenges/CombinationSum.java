/*
Combination Sum
Medium
Array
Backtracking
Recursion

Problem
You are given an array of distinct integers candidates and an integer target.

Your task is to find all unique combinations of numbers from candidates whose sum equals target.

Important rules:
- You can use the same number multiple times.
- Different combinations must be unique.
- The order of combinations does not matter.
Example 1
Input:
candidates = [2, 3, 6, 7]
target = 7

Output:
[[2, 2, 3], [7]]


Explanation:
- 2 + 2 + 3 = 7
- 7 = 7
Example 2
Input:
candidates = [2, 3, 5]
target = 8

Output:
[[2, 2, 2, 2],
 [2, 3, 3],
 [3, 5]]


Example 3
Input:
candidates = [2]
target = 1

Output:
[]


Constraints
- 1 <= candidates.length <= 30
- 2 <= candidates[i] <= 40
- All elements of candidates are distinct.
- 1 <= target <= 40
Your task
Write a complete Java program using Recursion and Backtracking.

Hint: Use these three things:
1. index – Current candidate position.
2. current – Stores the current combination.
3. target – Remaining sum required.
*/

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {

    public static List<List<Integer>> combinationSum(
            int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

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

        // Base condition: target reached
        if (target == 0) {

            result.add(new ArrayList<>(current));

            return;
        }

        // Stop if target becomes negative
        if (target < 0) {
            return;
        }

        // Try candidates starting from current index
        for (int i = index; i < candidates.length; i++) {

            // Choose
            current.add(candidates[i]);

            // Explore (same index allows reuse)
            backtrack(
                candidates,
                target - candidates[i],
                i,
                current,
                result
            );

            // Backtrack
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] candidates = {2, 3, 6, 7};

        int target = 7;

        List<List<Integer>> result =
                combinationSum(candidates, target);

        System.out.println("Candidates: "
                + java.util.Arrays.toString(candidates));

        System.out.println("Target: " + target);

        System.out.println("Valid combinations:");

        for (List<Integer> combination : result) {
            System.out.println(combination);
        }
    }
}
