/*
Rotate Array
Medium
 Array · Two Pointers

Problem
Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.

You must modify the array in-place.
Example 1
Input:
nums = [1,2,3,4,5,6,7]
k = 3


Output:
[5,6,7,1,2,3,4]


Explanation:

Rotate 1 step to the right:

[7,1,2,3,4,5,6]

Rotate 2 steps to the right:

[6,7,1,2,3,4,5]

Rotate 3 steps to the right:

[5,6,7,1,2,3,4]
Example 2
Input:
nums = [-1,-100,3,99]
k = 2


Output:
[3,99,-1,-100]


Constraints
- 1 <= nums.length <= 10⁵
- -2³¹ <= nums[i] <= 2³¹ - 1
- 0 <= k <= 10⁵
*/
import java.util.Arrays;

public class RotateArray {

    // Method to rotate the array
    public static void rotate(int[] nums, int k) {

        int n = nums.length;

        // Handle k greater than array length
        k = k % n;

        // Step 1: Reverse entire array
        reverse(nums, 0, n - 1);

        // Step 2: Reverse first k elements
        reverse(nums, 0, k - 1);

        // Step 3: Reverse remaining elements
        reverse(nums, k, n - 1);
    }

    // Method to reverse a portion of the array
    public static void reverse(int[] nums, int start, int end) {

        while (start < end) {

            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4, 5, 6, 7};

        int k = 3;

        System.out.println("Before Rotation:");
        System.out.println(Arrays.toString(nums));

        rotate(nums, k);

        System.out.println("After Rotation:");
        System.out.println(Arrays.toString(nums));
    }
}

