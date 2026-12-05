package T13_Practice;

import java.util.Scanner;
/*
Your program generates all possible permutations of a String using recursion.
Recursion means a method calling itself.
void fun() {
    fun();
}
However, recursion needs a stopping condition. Otherwise, it will continue 
indefinitely until a StackOverflowError occurs.
Your method has a stopping condition called the base case.
*/
public class P8_StringPermutation {
	public static void generatePermutations(String str, String ans) {//Recursive Method
		// Base case: if string is empty, print the accumulated answer
		if (str.length() == 0) {
			System.out.println(ans);
			return;
		}/*
str = ""
ans = ABC
If no characters are remaining in the String, execute the if block.  
*/

		// Try placing each character at the current position
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i); // pick a character
			// remaining string after removing c
			String rest = str.substring(0, i) + str.substring(i + 1);
			generatePermutations(rest, ans + c);//Recursion Happening Here
		}
/*
This loop selects each character of the remaining String one by one.
Suppose:
str = "ABC";
*char c = str.charAt(i);
If:
str = "ABC";
then:
i = 0 → c = A
i = 1 → c = B
i = 2 → c = C
The selected character is stored in the variable c.

*String rest = str.substring(0, i) + str.substring(i + 1);
Its purpose is:
Remove the selected character from the String and store all the remaining 
characters in rest.
str.substring(0, i)
Gets the characters before the selected character.
str.substring(i + 1)
Gets the characters after the selected character.

Case 1: i = 0
Selected character:
char c = str.charAt(0);
So:
c = A
Now:
str.substring(0, 0)
Returns:
""
Because the starting and ending indexes are both 0.
Next:
str.substring(1)
Returns:
"BC"
Now concatenate:
String rest = "" + "BC";

Result:
rest = "BC"
So A is removed.
Selected A is removed. Remaining String is BC.

Case 2: i = 1
Selected character:
char c = str.charAt(1);
So:
c = B
Now:
str.substring(0, 1)
Returns:
A

And:
str.substring(2)
Returns:
C

Concatenation:
String rest = "A" + "C";
Result:
rest = "AC"
So B is removed.

Case 3: i = 3,
str.substring(3)
Returns:
"" // Empty Bcz Nothing At Index 3
Concatenation:
String rest = "AB" + "";

Result:
rest = "AB"
So C is removed.
C removed , rest = AB 

Summary
i	Selected c	First substring	Second substring	rest
0	A				""				"BC"			BC
1	B				"A"				"C"				AC
2	C				"AB"			""				AB
 
*Let's understand ans + c.
Suppose:
ans = "";// first loop runs thats why string and is empty and selected character is "A"
c = 'A';
Then:
ans + c
becomes:
"A"

Next, suppose:
ans = "A";// In 2nd Loop ans Contains A
c = 'B';
Then:
ans + c
becomes:
"AB"

Finally:
ans = "AB";
c = 'C';
Then:
ans + c
becomes:
"ABC"
So each recursive call adds one selected character to the answer.
 */
}

public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Read input string
		System.out.println("Enter String");
		String s = sc.nextLine();

		System.out.println();
		generatePermutations(s, "");/*(String str , String ans)
Argument	Meaning
str	Characters that are still remaining
ans	Characters already selected and arranged 
Here, ans is an empty String.
The method will gradually move characters from str into ans.
   */
		sc.close();
		}
}
