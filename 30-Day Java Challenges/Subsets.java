/*
Subsets
Medium
 Array · Backtracking · Bit Manipulation

Problem
Given an integer array nums of unique elements, return all possible subsets (the power set).

The solution set must not contain duplicate subsets. Return the solution in any order.
Example 1
Input:
nums = [1, 2, 3]


Output:
[
  [],
  [1],
  [2],
  [3],
  [1,2],
  [1,3],
  [2,3],
  [1,2,3]
]


Example 2
Input:
nums = [0]


Output:
[[], [0]]


Constraints
- 1 <= nums.length <= 10
- -10 <= nums[i] <= 10
- All the numbers of nums are unique.
*/

import java.util.*;

public class Subsets {

    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, 0, new ArrayList<>(), result);

        return result;
    }

    public static void backtrack(
        int[] nums,
        int index,
        List<Integer> current,
        List<List<Integer>> result
    ) {

        // Store the current subset
        result.add(new ArrayList<>(current));

        // Try remaining elements
        for (int i = index; i < nums.length; i++) {

            // Include current element
            current.add(nums[i]);

            // Recursion
            backtrack(nums, i + 1, current, result);

            // Backtracking: remove last element
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        List<List<Integer>> result = subsets(nums);

        System.out.println("Input: " + Arrays.toString(nums));

        System.out.println("All Subsets:");

        for (List<Integer> subset : result) {
            System.out.println(subset);
        }

        System.out.println("Total Subsets: " + result.size());
    }
}
