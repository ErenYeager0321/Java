package T13_Practice;
import java.util.Scanner;
/*
*Two-pointer technique
i	Checks every character in the original array
j	Stores the position where the next non-vowel character should be placed

Think of i as a reader and j as a writer.
- i moves through every character.
- j moves only when a character is not a vowel.
This is called the two-pointer technique.

*Easy interview answer
The indexOf() method searches for a character in a String. If the 
character is found, it returns its index. If it is not found, it 
returns -1. In my program, I use this method to check whether a 
character belongs to the vowel String.
 */
public class P6_RemoveAllVowels {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read input string from user
		// TODO: Remove all vowels from the string
		// TODO: Print the resulting string
		String s = sc.nextLine();
		char arr[] = s.toCharArray();
		int j=0;// it will Store Character And i will read every char and checks if ti is Vowel or not
		for (int i=0; i<arr.length; i++) {
			if (!isVowel(arr[i])) {// If character is vowel so J will not accept
				arr[j] = arr[i];
				j++;
			}
		}

		String s1 = new String(arr, 0, j);//(arrayname , start index , end index)
		System.out.println(s1);
		sc.close();
}

public static boolean isVowel(char c) {
		System.out.println("aeiouAEIOU".indexOf(c) != -1);
		return "aeiouAEIOU".indexOf(c) != -1;
	}
/*
What is indexOf()?
indexOf() is a predefined String method.
It searches for a character or substring inside a String.
Syntax:
string.indexOf(character);
It returns the index of the character if found.
If the character is not found, it returns:
-1
Example 1
"aeiouAEIOU".indexOf('a')
Output:
0
Because 'a' is present at index 0.
"aeiouAEIOU".indexOf('B')
Output:
-1

"aeiouAEIOU".indexOf(c) != -1
!= means not equal to.
The condition checks whether the result of indexOf() is different from -1.
Character	indexOf()	!= -1	Is vowel?
'a'				0		true	Yes
'e'				1		true	Yes
'u'				4		true	Yes
'A'				5		true	Yes
'B'				-1		false	No
'z'				-1		false	No

System.out.println("aeiouAEIOU".indexOf(c) != -1);
This line prints the result of the vowel check.
For example:
isVowel('B')
It prints:
false
And:
isVowel('a')
It prints:
true
Important: This print statement is only for understanding or debugging. 
It is not required for removing vowels.
 */
}
