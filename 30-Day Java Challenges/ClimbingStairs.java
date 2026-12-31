/*
Climbing Stairs
Easy
Dynamic Programming

Problem
You are climbing a staircase. It takes n steps to reach the top.

Each time, you can either climb 1 step or 2 steps.

How many distinct ways can you climb to the top?
Example 1
Input: n = 2
Output: 2

Explanation:
1. 1 step + 1 step
2. 2 steps


Example 2
Input: n = 3
Output: 3

Explanation:
1. 1 step + 1 step + 1 step
2. 1 step + 2 steps
3. 2 steps + 1 step


Constraints
- 1 <= n <= 45
Hint
Think about these questions:
- If you are standing at step n, where could you have come from?
- Can you calculate the answer using the previous two steps?
*/
public class ClimbingStairs {

    public static int climbStairs(int n) {

        if (n <= 2) {
            return n;
        }

        int first = 1;
        int second = 2;

        for (int i = 3; i <= n; i++) {

            int third = first + second;

            first = second;
            second = third;
        }

        return second;
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println(climbStairs(n));
    }
}

