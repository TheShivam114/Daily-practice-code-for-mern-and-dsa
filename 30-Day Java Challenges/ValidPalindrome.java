/*
Valid Palindrome
Easy
 String | Two Pointers

Question
Given a string s, determine whether it is a palindrome.

A string is a palindrome if, after converting all uppercase letters into lowercase and removing all non-alphanumeric characters, it reads the same forward and backward.

Return true if it is a palindrome; otherwise, return false.
Example 1
Input: s = "A man, a plan, a canal: Panama"

Output: true


Explanation: After removing spaces and special characters and converting to lowercase:
amanaplanacanalpanama


It reads the same forward and backward.
Example 2
Input: s = "race a car"

Output: false


Example 3
Input: s = " "

Output: true


Constraints
- 1 <= s.length <= 2 * 10⁵
- s consists of printable ASCII characters.
*/

public class ValidPalindrome {

    public static boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric characters from left
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                continue;
            }

            // Skip non-alphanumeric characters from right
            if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
                continue;
            }

            // Compare characters ignoring case
            if (Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "A man, a plan, a canal: Panama";

        boolean result = isPalindrome(s);

        System.out.println("Is Palindrome: " + result);
    }
}
