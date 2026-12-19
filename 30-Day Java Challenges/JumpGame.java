/*
on: "Give me another question."
LeetCode 55 – Jump Game
Medium
Array
Greedy

Problem:

You are given an integer array nums. You are initially positioned at the first index of the array.

Each element represents the maximum jump length you can make from that position.

Return true if you can reach the last index, or false otherwise.

Example 1:
Input: nums = [2,3,1,1,4]
Output: true


Explanation:
- Start at index 0.
- Jump 1 step to index 1.
- Jump 3 steps to the last index.
Example 2:
Input: nums = [3,2,1,0,4]
Output: false


Explanation:
- You will eventually reach index 3.
- At index 3, the maximum jump length is 0.
- You cannot reach the last index.
Constraints:
- 1 <= nums.length <= 10⁴
- 0 <= nums[i] <= 10⁵
Your task: Solve this problem using Java.
*/


import java.util.Arrays;

public class JumpGame {

    public static boolean canJump(int[] nums) {

        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {

            // Check whether current index is reachable
            if (i > maxReach) {
                return false;
            }

            // Find the farthest reachable index
            maxReach = Math.max(maxReach, i + nums[i]);

            // Check whether we can reach the last index
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, 1, 1, 4};

        boolean result = canJump(nums);

        System.out.println("Input: " + Arrays.toString(nums));
        System.out.println("Can reach last index: " + result);
    }
}
