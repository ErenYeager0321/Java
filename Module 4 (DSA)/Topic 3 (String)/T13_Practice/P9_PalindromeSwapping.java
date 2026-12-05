package T13_Practice;
import java.util.Scanner;
/*
*A String can be rearranged into a palindrome if:
- Every character has an even frequency, OR
- Exactly one character has an odd frequency.

Your Java program checks whether a String can be rearranged to form a 
palindrome by swapping or changing the positions of its characters.

It does not actually perform the swapping. It only checks whether a 
palindrome arrangement is possible.

For example:
Input	Can form palindrome?	Possible palindrome
civic	Yes	civic
aabb	Yes	abba
aabbc	Yes	abcba
abc	No	Not possible
aabbcc	Yes	abccba

 */
public class P9_PalindromeSwapping {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A String");
		String s = sc.nextLine().toLowerCase();
		char arr[] = s.toCharArray();
		int[] count = new int[256]; /* ASCII size
It creates an integer array of size 256.
Why 256?
Because your code is designed for ASCII characters, whose values range from 0 to 255.
Each index represents a character's numeric value.
For example, in ASCII:
Character	ASCII value
a	97		*/
		// Count frequency of each character
		for (int i = 0; i < arr.length; i++) {
			count[arr[i]]++;
		}
		
		// Count odd frequencies
		int oddCount = 0;
		for (int freq : count) {
			if (freq % 2 != 0) {
				oddCount++;
			}
		}
		
		// Check palindrome condition
		if (oddCount <= 1) {
			System.out.println("The string '" + s + "' can be rearranged to form a palindrome.");
		} else {
			System.out.println("The string '" + s + "' cannot be rearranged to form a palindrome.");
		}
		sc.close();
	}
}
