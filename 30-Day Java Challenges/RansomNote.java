/*
Ransom Note
Easy
 String | Hashing | Array


Question:

Given two strings ransomNote and magazine, return true if ransomNote can be constructed using the letters from magazine, and false otherwise.

Each letter in magazine can only be used once.
Example 1
Input:
ransomNote = "a"
magazine = "b"

Output: false


Example 2
Input:
ransomNote = "aa"
magazine = "ab"

Output: false


Example 3
Input:
ransomNote = "aa"
magazine = "aab"

Output: true


Constraints
- 1 <= ransomNote.length <= 10⁵
- 1 <= magazine.length <= 10⁵
- Both strings contain lowercase English letters.
Your task
Write a Java program using:
1. public class RansomNote
2. public static boolean canConstruct()
3. int[] count = new int[26]
4. for loop
5. main() method
*/

public class RansomNote {

    public static boolean canConstruct(String ransomNote, String magazine) {

        // Create an array for 26 lowercase letters
        int[] count = new int[26];

        // Count characters in magazine
        for (int i = 0; i < magazine.length(); i++) {
            char ch = magazine.charAt(i);
            count[ch - 'a']++;
        }

        // Check characters required by ransomNote
        for (int i = 0; i < ransomNote.length(); i++) {

            char ch = ransomNote.charAt(i);

            // If character is not available
            if (count[ch - 'a'] == 0) {
                return false;
            }

            // Use the character
            count[ch - 'a']--;
        }

        return true;
    }

    public static void main(String[] args) {

        String ransomNote = "aa";
        String magazine = "aab";

        boolean result = canConstruct(ransomNote, magazine);

        System.out.println("Can Construct: " + result);
    }
}
