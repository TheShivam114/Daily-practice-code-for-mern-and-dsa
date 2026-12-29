/*
Longest Common Prefix
Easy
String
Trie

Problem:

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".

Example 1:
Input: strs = ["flower", "flow", "flight"]

Output: "fl"


Example 2:
Input: strs = ["dog", "racecar", "car"]

Output: ""

Explanation: There is no common prefix.


Example 3:
Input: strs = ["interview", "internet", "internal"]

Output: "inter"


Constraints:
- 1 <= strs.length <= 200
- 0 <= strs[i].length <= 200
- strs[i] consists of only lowercase English letters if non-empty.
Hint: Compare characters at the same index in every string. Stop when you find a mismatch.
*/
public class LongestCommonPrefixa {

    public static String longestCommonPrefix(String[] strs) {

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {

            while (!strs[i].startsWith(prefix)) {

                prefix = prefix.substring(0, prefix.length() - 1);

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

        System.out.println(result);
    }
}