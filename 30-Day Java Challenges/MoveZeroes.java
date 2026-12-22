/*
Move Zeroes
Easy
Array
Two Pointers

Problem
You are given an integer array nums.

Move all 0s to the end of the array while maintaining the relative order of all non-zero elements.

You must do this in-place, without making a copy of the array.
Example 1
Input:  nums = [0, 1, 0, 3, 12]

Output: [1, 3, 12, 0, 0]


Example 2
Input:  nums = [0]

Output: [0]


Constraints
- 1 <= nums.length <= 10⁴
- -2³¹ <= nums[i] <= 2³¹ - 1
Your task
Write a complete Java program that:
1. Moves all zeros to the end.
2. Maintains the original order of non-zero elements.
3. Modifies the original array.
4. Does not create another array.
*/

import java.util.Arrays;

public class MoveZeroes {

    public static void moveZeroes(int[] nums) {

        int k = 0;

        // Step 1: Move non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {

                nums[k] = nums[i];

                k++;
            }
        }

        // Step 2: Fill remaining positions with zeros
        while (k < nums.length) {

            nums[k] = 0;

            k++;
        }
    }

    public static void main(String[] args) {

        int[] nums = {0, 1, 0, 3, 12};

        System.out.println("Original Array: "
                + Arrays.toString(nums));

        moveZeroes(nums);

        System.out.println("Modified Array: "
                + Arrays.toString(nums));
    }
}

