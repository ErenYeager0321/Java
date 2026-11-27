package T6_Queue_ArrayDeque;

import java.util.ArrayDeque;
import java.util.Scanner;

/*
Task:
Create a Java program that reverses a given string using Java Generics with ArrayDeque. Your program should:
1. Read a string s representing the text to be reversed.
2. Use an ArrayDeque to store the characters of the string.
3. Reverse the string by removing characters from the end of the deque and appending them to a new string.
4. Print the reversed string. 
*/

public class P2_ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the input string
		// TODO: Use ArrayDeque to store characters of the string
		// TODO: Reverse the string using ArrayDeque
		// TODO: Print the reversed string
		ArrayDeque<Character> ad = new ArrayDeque<>();
		System.out.println("Enter String");
		String s = sc.next();
		for(int i=0; i<s.length(); i++) {
			ad.addFirst(s.charAt(i));
		}

		while(!ad.isEmpty()) {
			System.out.print(ad.poll());
		}
		sc.close();
		//Or
		/*
		Iterator itr = ad.iterator();
		while(itr.hasNext()) {
			System.out.print(itr.next());
		}
		 */
	}
}
