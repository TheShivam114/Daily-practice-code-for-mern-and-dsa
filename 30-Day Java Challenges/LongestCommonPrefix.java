/*
Longest Common Prefix
Easy
 String | Array

Question
Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".
Example 1
Input: strs = ["flower", "flow", "flight"]

Output: "fl"


Explanation: All three strings start with "fl".
Example 2
Input: strs = ["dog", "racecar", "car"]

Output: ""


Explanation: There is no common prefix among the input strings.
Example 3
Input: strs = ["apple", "application", "apply"]

Output: "appl"


Constraints
- 1 <= strs.length <= 200
- 0 <= strs[i].length <= 200
- strs[i] consists of lowercase English letters if non-empty.
*/

public class LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {

        // Take the first string as prefix
        String prefix = strs[0];

        // Check remaining strings
        for (int i = 1; i < strs.length; i++) {

            // Reduce prefix until it matches
            while (!strs[i].startsWith(prefix)) {

                prefix = prefix.substring(0, prefix.length() - 1);

                // No common prefix found
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }

    public static void main(String[] args) {

        String[] strs = {"flower", "flow", "flight"};

        String result = longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: " + result);
    }
}

