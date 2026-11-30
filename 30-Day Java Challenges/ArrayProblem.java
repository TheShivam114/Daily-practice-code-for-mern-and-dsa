/*
3Sum (LeetCode 15)
Medium
 Array | Sorting | Two Pointers


Question:

Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that:
- i != j, i != k, and j != k.
- nums[i] + nums[j] + nums[k] == 0.
The solution set must not contain duplicate triplets.

Example 1:
Input: nums = [-1, 0, 1, 2, -1, -4]

Output: [[-1, -1, 2], [-1, 0, 1]]


Explanation:
- (-1) + (-1) + 2 = 0
- (-1) + 0 + 1 = 0
Example 2:
Input: nums = [0, 1, 1]

Output: []


Example 3:
Input: nums = [0, 0, 0]

Output: [[0, 0, 0]]


Constraints
- 3 <= nums.length <= 3000
- -10⁵ <= nums[i] <= 10⁵
Your Task
Try solving it in Java using:
1. Arrays.sort()
2. Three pointers (i, left, right)
3. while loop
4. main() method
*/


import java.util.*;

public class ArrayProblem {

    public static List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {

            // Skip duplicate first numbers
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < n - 2; j++) {

                // Skip duplicate second numbers
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right) {

                    long sum = (long) nums[i] + nums[j]
                             + nums[left] + nums[right];

                    if (sum == target) {

                        result.add(Arrays.asList(
                            nums[i], nums[j],
                            nums[left], nums[right]
                        ));

                        left++;
                        right--;

                        // Skip duplicates
                        while (left < right &&
                               nums[left] == nums[left - 1]) {
                            left++;
                        }

                        while (left < right &&
                               nums[right] == nums[right + 1]) {
                            right--;
                        }

                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {1, 0, -1, 0, -2, 2};

        int target = 0;

        List<List<Integer>> answer = fourSum(nums, target);

        System.out.println("Quadruplets: " + answer);
    }
}
