package T5_Generics_LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class P3_Comparing2Lists {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of elements for the first LinkedList (n1)
		// TODO: Create the first LinkedList to store integers
		// TODO: Read and add n1 integers to the first LinkedList
		// TODO: Read the number of elements for the second LinkedList (n2)
		// TODO: Create the second LinkedList to store integers
		// TODO: Read and add n2 integers to the second LinkedList
		// TODO: Compare the two LinkedLists
		// TODO: Print whether they are identical or not
		System.out.println("Enter Size Of First LL");
		int n = sc.nextInt();
		LinkedList<Integer> ll = new LinkedList<Integer>();

		System.out.println("Enter Elements of 1st LL");

		for(int i=0; i<n; i++) {
			ll.add(sc.nextInt());
		}
		System.out.println("Enter Size Of 2nd LL");
		int n1 = sc.nextInt();
		LinkedList<Integer> l11 = new LinkedList<Integer>();
		System.out.println("Enter Elements of 2nd LL");

		for(int i=0; i<n1; i++) {
			l11.add(sc.nextInt());
		}

		if(ll.equals(l11)) {
			System.out.println("The two LinkedLists are identical.");
		} 
		else {
			System.out.println("The two LinkedLists are not identical.");
		}
		sc.close();
		}
}
