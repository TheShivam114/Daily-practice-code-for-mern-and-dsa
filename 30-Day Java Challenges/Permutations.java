/*
Permutations
Medium
Backtracking
Array

Problem:

Given an array of distinct integers nums, return all the possible permutations. You can return the answer in any order.

A permutation is an arrangement of all elements in a specific order.

Example 1:
Input: nums = [1, 2, 3]

Output:
[
  [1, 2, 3],
  [1, 3, 2],
  [2, 1, 3],
  [2, 3, 1],
  [3, 1, 2],
  [3, 2, 1]
]


Example 2:
Input: nums = [0, 1]

Output: [[0, 1], [1, 0]]


Example 3:
Input: nums = [1]

Output: [[1]]


Constraints:
- 1 <= nums.length <= 6
- -10 <= nums[i] <= 10
- All integers in nums are unique.
*/
import java.util.*;

public class Permutations {

    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(
            int[] nums,
            boolean[] used,
            List<Integer> current,
            List<List<Integer>> result) {

        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            used[i] = true;
            current.add(nums[i]);

            backtrack(nums, used, current, result);

            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        List<List<Integer>> result = permute(nums);

        System.out.println(result);
    }
}
