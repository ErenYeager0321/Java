package T4_List_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class P2_Retrieve {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of elements (n)
		// TODO: Create an ArrayList to store integers
		// TODO: Add elements to the ArrayList using add() method
		// TODO: Read index and print the element at that index using get()
		System.out.println("Enter Size Of Array");
		int n = sc.nextInt();
		ArrayList al = new ArrayList(n);
		System.out.println("Enter Elements");
		for (int i=0; i<n; i++) {
		al.add(sc.nextInt());
		}
		System.out.println("Enter Index ");
		int m = sc.nextInt();
		System.out.println("Element at index " + m + ": " + al.get(m));
		sc.close();
	}
}
