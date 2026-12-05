package T13_Practice;

import java.util.Scanner;
/*
*Longest Palindromic Substring

Write a Java program to find the longest palindromic substring in a given string. Your program should:
1. Ask the user to input a string.
2. Find and print the longest palindromic substring.
3. If there are multiple substrings of the same maximum length, return any one of them.

Sample Input:
babad
Sample Output:
bab

1) Sample Input
cbbd

Sample Output
bb

Interview Q.
Q.1 What is the Expand Around Center technique?
It is a technique used to find palindromes by selecting a center and 
expanding outward while the characters on both sides are equal.

Q.2 Why are two center checks required?
Because palindromes can have odd length (bab) or even length (abba).
 */
public class P4_LongestPalindromme {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		sc.close();

		String longest = longestPalindrome(s);
		System.out.println(longest);
}

// Function to find longest palindromic substring
public static String longestPalindrome(String s) {
		if (s == null || s.length() < 1) 
			return "";
	
		int start = 0, end = 0;
/*
babad
If the palindrome is:
bab	
So:
start = 0;
end = 2;
These indexes help us extract the substring later.

for (int i = 0; i < s.length(); i++) {
This loop checks every character as a possible center of a palindrome.
0	b
1	a
2	b

 */
		for (int i = 0; i < s.length(); i++) {
			int len1 = expandAroundCenter(s, i, i); /* For odd(3)-length String/palindrome
The middle character is:
a
Indexes:
b  a  b
0  1  2
The center is at index 1.
So the method is called like this:
expandAroundCenter(s, 1, 1);
Both left and right start at the same index.
Odd-length palindrome
b
left
a
center
b
right
Both pointers move outward and compare characters.
*/		
			int len2 = expandAroundCenter(s, i, i + 1); /*For even-length String/palindrome
Ex.
abba
There is no single middle character. The center lies between the two b characters.
For even-length palindrome, the method starts with:
expandAroundCenter(s, i, i + 1);
Here:
- left = i
- right = i + 1
It compares two adjacent characters.
For "abba", the center is between indexes 1 and 2.	
	

*/
			int len = Math.max(len1, len2);
		
			if (len > end - start) {
				start = i - (len - 1) / 2;
				end = i + len / 2;/*
if (len > end - start) {
This checks whether the newly found palindrome is longer than the previously stored palindrome.

If it is longer, update the starting and ending indexes.
Update starting index
start = i - (len - 1) / 2;
This calculates the starting index of the palindrome.

Update ending index
end = i + len / 2;
This calculates the ending index of the palindrome.

babad
Suppose:
i = 1;
len = 3;
Starting index:
start = 1 - (3 - 1) / 2;
start = 1 - 1;
start = 0;

Ending index:
end = 1 + 3 / 2;
Integer division in Java gives:
3 / 2 = 1;
Therefore:
end = 2;
The palindrome is:
bab
	*/		}
		}
		return s.substring(start, end + 1);/*
herefore, we use:
end + 1
Example:
s = "babad";
start = 0;
end = 2;
Then:
s.substring(0, 3);
Output:
bab		*/
		}

		// Expand from the center and return palindrome length
		private static int expandAroundCenter(String s, int left, int right) {/*
 It checks how far a palindrome can expand from its center and returns its length.
- s → Original String
- left → Left pointer
- right → Right pointer	
*left >= 0
The left pointer must not go outside the String.
*right < s.length()
The right pointer must not go outside the String.
*s.charAt(left) == s.charAt(right)
The characters on both sides must be equal.
If all conditions are true, the palindrome can expand.
 */
			while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}
/*
*left-- moves the left pointer one position backward.
*right++ moves the right pointer one position forward.

*return right - left - 1;
This formula calculates the palindrome length.
Suppose the palindrome is:
bab
After expansion, the pointers move one position beyond the palindrome.
b a b
↑     ↑
left  right

The actual pointer positions after the loop are:
left = -1;
right = 3;			 

right - left - 1
3 - (-1) - 1 = 3
3
The palindrome length is 3.
*/
		return right - left - 1;
		
	}
}
