/*
Longest Substring Without Repeating Characters
Medium
 String | Sliding Window | HashSet

1. Question
Given a string s, find the length of the longest substring without repeating characters.

Return the length of the longest substring that contains no duplicate characters.
2. Examples
Example 1:
Input: s = "abcabcbb"

Output: 3

Explanation: "abc" is the longest substring
without repeating characters.


Example 2:
Input: s = "bbbbb"

Output: 1

Explanation: "b" is the longest substring.


Example 3:
Input: s = "pwwkew"

Output: 3

Explanation: "wke" is the longest substring.


3. Constraints
- 0 <= s.length <= 5 * 10⁴
- s consists of English letters, digits, symbols and spaces.
*/

import java.util.HashSet;

public class Longestubstring {

    public static int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            // Remove duplicate characters
            while (set.contains(s.charAt(right))) {

                set.remove(s.charAt(left));
                left++;
            }

            // Add current character
            set.add(s.charAt(right));

            // Calculate maximum length
            int length = right - left + 1;

            maxLength = Math.max(maxLength, length);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s = "abcabcbb";

        int result = lengthOfLongestSubstring(s);

        System.out.println("Longest Substring Length: " + result);
    }
}
