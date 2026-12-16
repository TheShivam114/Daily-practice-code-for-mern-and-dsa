/*
 Permutations II
Medium
Topics
premium lock icon
Companies
Given a collection of numbers, nums, that might contain duplicates, return all possible unique permutations in any order.

 

Example 1:

Input: nums = [1,1,2]
Output:
[[1,1,2],
 [1,2,1],
 [2,1,1]]
Example 2:

Input: nums = [1,2,3]
Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 

Constraints:

1 <= nums.length <= 8
-10 <= nums[i] <= 10
*/

import java.util.*;

public class PermutationsII {

    public static List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        // Sort the array to bring duplicates together
        Arrays.sort(nums);

        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), result);

        return result;
    }

    public static void backtrack(
        int[] nums,
        boolean[] used,
        List<Integer> current,
        List<List<Integer>> result
    ) {

        // If permutation contains all elements
        if (current.size() == nums.length) {

            result.add(new ArrayList<>(current));
            return;
        }

        // Try every available element
        for (int i = 0; i < nums.length; i++) {

            // Skip already used elements
            if (used[i]) {
                continue;
            }

            // Skip duplicate permutations
            if (i > 0 &&
                nums[i] == nums[i - 1] &&
                !used[i - 1]) {

                continue;
            }

            // Choose the element
            current.add(nums[i]);
            used[i] = true;

            // Explore next position
            backtrack(nums, used, current, result);

            // Backtrack: undo the choice
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 2};

        List<List<Integer>> result = permuteUnique(nums);

        System.out.println("Input: " + Arrays.toString(nums));

        System.out.println("Unique Permutations:");

        for (List<Integer> permutation : result) {
            System.out.println(permutation);
        }

        System.out.println("Total: " + result.size());
    }
}

