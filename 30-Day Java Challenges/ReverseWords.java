/*
Reverse Words in a String
Medium
 String | Two Pointers

Question
Given an input string s, reverse the order of the words.

A word is defined as a sequence of non-space characters. Words in s will be separated by at least one space.

Return a string of the words in reverse order, joined by a single space.
Example 1
Input: s = "the sky is blue"

Output: "blue is sky the"


Example 2
Input: s = "  hello world  "

Output: "world hello"


Example 3
Input: s = "a good   example"

Output: "example good a"


Constraints
- 1 <= s.length <= 10⁴
- s contains English letters, digits, and spaces.
- There is at least one word in s.
*/

public class ReverseWords {

    public static String reverseWords(String s) {

        // Remove extra spaces and split into words
        String[] words = s.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        // Traverse words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            if (i > 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s = "the sky is blue";

        String answer = reverseWords(s);

        System.out.println("Reversed String: " + answer);
    }
}
