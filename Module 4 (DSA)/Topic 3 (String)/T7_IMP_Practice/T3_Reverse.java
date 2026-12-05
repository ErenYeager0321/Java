package T7_IMP_Practice;

import java.util.Scanner;
/*
 * Ways Of Reversing String of Single Word Not a Line ,Char By Char 
 * 1. Using StringBuffers Sb.reverse method
 * 2. Using StringBuffer But Not sb.revers But Using A Empty String Var And For Loop that Runs Backward Stores Each Char In Rev Variable
 * 3. Using 2 String Arrays And For Loop *arr2[j] = arr[i] , char arr2[]=new char[arr.length];
 */
public class T3_Reverse {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter a string");
		String str = scan.next();
		System.out.println("ORIGINAL STRING : "+str);
		
		StringBuffer sb = new StringBuffer(str);// Another way Reversing Without Sb.reverse
		String rev="";// Empty String To Store Reverse String Characters From Loop
		for(int i=str.length()-1;i>=0;i--) {// This Will Traverse Striing Backward Char by Char
			rev = rev + str.charAt(i);
		}/* Ex. J  A  V  A Length Is 4 but max index 3 thats length-1
				0  1  2  3
int i = str.length() - 1	Start from the last index
i >= 0						Continue until index 0
i--							Decrease the index by 1
charAt() returns the character present at the specified index.
For "JAVA": Loop Start From 3 And goes to 0 also Stores Each Char In rev 
i	str.charAt(i)
3	A
2	V
1	A
0	J
rev = rev + str.charAt(i) It adds the current character to the end of rev.
Dry run with "JAVA"
Initial value: rev = ""
Iteration	Character	New rev
3				A		A
2				V		AV
1				A		AVA
0				J		AVAJ
*/
		System.out.println("REVERSED STRING : "+rev);
		
		if(str.equals(rev)) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not palindrom");
		}
		scan.close();
	}
}
