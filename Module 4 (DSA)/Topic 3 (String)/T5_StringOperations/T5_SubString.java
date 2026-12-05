package T5_StringOperations;

import java.util.Scanner;

public class T5_SubString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Ask user for input string
		// TODO: Ask user for two indices(Startng Index And Last Index
		// TODO: Print the substring between the two indices
		System.out.println("Enter A String Line");
		String s = sc.nextLine();
		System.out.println("Enter First Index And Last Index");
		int a1 = sc.nextInt();
		int a2 = sc.nextInt();
		if ( a1 >= 0 && a2 >= 0 && a1 < s.length() && a2 < s.length() ) {
			System.out.println("The substring is " + s.substring(a1, a2) + ".");
		} else {
			System.out.println("Invalid indices.");
		}
		sc.close();
	}
}
