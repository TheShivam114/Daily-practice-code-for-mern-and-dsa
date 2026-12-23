/*
Letter Combinations of a Phone Number
Medium
String
Backtracking
Recursion

1. Understand the problem
You are given a string containing digits from 2 to 9.

Each digit represents some letters, just like the keypad of a mobile phone.

Your task is to generate all possible letter combinations.
Phone keypad mapping
2
a b c


3
d e f


4
g h i


5
j k l


6
m n o


7
p q r s


8
t u v


9
w x y z



Example 1
Input: digits = "23"

Output:
["ad","ae","af",
 "bd","be","bf",
 "cd","ce","cf"]


Why?
- Digit 2 represents a, b, c.
- Digit 3 represents d, e, f.
- We combine every letter from the first digit with every letter from the second digit.
There are 3 × 3 = 9 combinations.
2. Approach – Backtracking
First, understand what backtracking means.

Backtracking is a technique where we build a possible answer step by step. When one choice is complete, we go back and try another choice.

For this problem:
1. Select a letter from the first digit.
2. Select a letter from the second digit.
3. Continue until all digits have been processed.
4. Store the completed combination.
5. Go back and try the next possible letter.
*/

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {

    public static List<String> generateParenthesis(int n) {

        List<String> result = new ArrayList<>();

        backtrack(result, new StringBuilder(), 0, 0, n);

        return result;
    }

    public static void backtrack(
            List<String> result,
            StringBuilder current,
            int open,
            int close,
            int n) {

        // Base condition
        if (current.length() == 2 * n) {

            result.add(current.toString());

            return;
        }

        // Add opening bracket
        if (open < n) {

            current.append('(');

            backtrack(result, current, open + 1, close, n);

            // Backtrack
            current.deleteCharAt(current.length() - 1);
        }

        // Add closing bracket
        if (close < open) {

            current.append(')');

            backtrack(result, current, open, close + 1, n);

            // Backtrack
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {

        int n = 3;

        List<String> result = generateParenthesis(n);

        System.out.println("Input: n = " + n);

        System.out.println("Valid Parentheses:");

        for (String combination : result) {

            System.out.println(combination);
        }

        System.out.println("Total combinations: " + result.size());
    }
}
