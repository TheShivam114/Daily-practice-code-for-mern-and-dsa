/*
Remove Element
Easy
Array
Two Pointers

Problem
You are given an integer array nums and an integer val.

Your task is to remove all occurrences of val from nums in-place.

Return the number of elements in nums that are not equal to val.

The order of the remaining elements may be changed. Only the first k elements of nums will be checked.
Example 1
Input: nums = [3,2,2,3], val = 3

Output: 2

Modified array: [2,2,_,_]


Explanation: There are two elements equal to 2, and both are not equal to val = 3.
Example 2
Input: nums = [0,1,2,2,3,0,4,2], val = 2

Output: 5

Modified array: [0,1,3,0,4,_,_,_]


Explanation: There are five elements that are not equal to 2.
Constraints
- 0 <= nums.length <= 100
- 0 <= nums[i] <= 50
- 0 <= val <= 100
*/

import java.util.Arrays;

public class RemoveElement {

    public static int removeElement(int[] nums, int val) {

        int k = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != val) {

                nums[k] = nums[i];

                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {

        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};

        int val = 2;

        int k = removeElement(nums, val);

        System.out.println("Number of remaining elements: " + k);

        System.out.println("Modified array: "
                + Arrays.toString(nums));

        System.out.println("Valid elements:");

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}

