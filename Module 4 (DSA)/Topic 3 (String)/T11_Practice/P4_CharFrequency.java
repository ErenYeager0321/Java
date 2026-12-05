package T11_Practice;

import java.util.Scanner;
/*
* Your program is used to count the frequency of every character in a String.
Character frequency means how many times a particular character appears in a String.
For example, in "banana":
* b appears 1 time
* a appears 3 times
* n appears 2 times
Your program uses a character array and a nested for loop. It also uses 
'\u0000' to mark characters that have already been counted, so they are 
not counted again.

What is '\u0000'?
It represents the null character, whose Unicode value is 0.
You are using it as a marker to identify characters that have already been counted.
For example, after counting all occurrences of a, your code changes the repeated a characters into null
characters.

*Inner Loop
This loop checks the characters after the current character.
Why i + 1 ?
Because the current character is already counted. We only need to search 
for its duplicates in the remaining array.

If i = 1, then:
currentchar = a
j starts from 2(Same a will be copunted again)

If it matches:
1. count++ increases the frequency.
2. arr[j] = '\u0000' marks that duplicate as already counted.

For example, while counting a in "banana":
Before:
[b, a, n, a, n, a]
After counting a:
[b, a, n, \0, n, \0]
count = 3


 */
public class P4_CharFrequency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 =  sc.nextLine();
		char arr[] = s1.toCharArray();
		
		for (int i = 0; i < arr.length; i++) {// Outer Will choose a Char from String And Inner Loop Will Traverse The String to Found Occurences Of that Character.
			if(arr[i]!='\u0000') {
			char currentchar = arr[i];
			int count = 1;
		
			for (int j = i+1; j <arr.length; j++) {
				if(arr[j]==currentchar) {
					count++;
					arr[j] = '\u0000';// it is used for Null Character
				}
			}
			System.out.println(currentchar+":"+count);
			}
		}
		sc.close();
	}
}
