package T5_Generics_LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class P2_FindOccurences {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of books (n)
		// TODO: Create a LinkedList to store book titles
		// TODO: Read and add n book titles to the LinkedList
		// TODO: Read the book title to search for
		// TODO: Find and print the first and last occurrence indices
		int n = sc.nextInt();
		LinkedList<String> ll = new LinkedList<String>();

		for(int i=0; i<n; i++) {
			ll.add(sc.next());
		}

		String n1 = sc.next();
		for(int i=0; i<n; i++) {
			if(ll.get(i).equals(n1)) {
				System.out.println("First occurrence of \""+n1+"\": "+i);
				break;
			}
		}

		if (ll.lastIndexOf(n1) == -1) {
			System.out.println("\""+n1+"\" is not present in the list.");
		} 
		else {
			System.out.println("Last occurrence of \""+n1+"\": "+ll.lastIndexOf(n1));
		}
		sc.close();
	}
}
