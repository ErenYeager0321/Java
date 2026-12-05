package T11_Practice;

import java.util.Scanner;
/*
This is another way to count the frequency of each character in a String, 
but instead of replacing duplicate characters with '\u0000', you are using 
a boolean array v[] to mark characters that have already been counted.
This method is easier to understand and keeps the original character array unchanged.

A boolean can store only two values:
• true
• false
By default, every element of a boolean array is false.

arr = [b, a, n, a, n, a]
v   = [false, false, false, false, false, false]
  
4. The if condition
	if (v[i] || arr[i] == ' ') {
	continue;
	}
	
	This condition has two parts.
	v[i]
	Checks whether the character at index i has already been counted.
	If v[i] is true, skip it.
	
	arr[i] == ' '
	Checks whether the current character is a space.
	If it is a space, skip it because you don't want to count spaces.
	
	continue
	continue skips the remaining statements of the current loop iteration and moves to the next iteration.
	
	Example:
	arr = [b, a, n, a, n, a]
	v = [false, false, false, true, false, true]
	
 */
public class P5_CharFrequency1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Ask user for input string
		// TODO: Count character frequencies
		// TODO: Print the results
		String s = sc.nextLine();
		s = s.toLowerCase();
		char[] arr = s.toCharArray();

		boolean v[] = new boolean[arr.length];
		System.out.println("Character Frequencies: ");
		for (int i=0; i<arr.length; i++) {
			if (v[i] || arr[i] == ' ') {
			continue;
			}
			int count = 1;
			for (int j=i+1; j<arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					v[j] = true;
				}
			}
			System.out.println(arr[i] + ": " + count);
		}
		sc.close();	
	}
}
