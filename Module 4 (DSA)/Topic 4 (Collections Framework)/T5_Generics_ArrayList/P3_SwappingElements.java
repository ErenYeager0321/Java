package T5_Generics_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class P3_SwappingElements {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of colors (n)
		// TODO: Create an ArrayList to store color names
		// TODO: Read and add n color names to the ArrayList
		// TODO: Print the list before swapping
		// TODO: Swap the first and third elements if possible
		// TODO: Print the list after swapping
		int n = sc.nextInt();
		ArrayList<String> al = new ArrayList<>(n);

		for(int i=0; i<n; i++) {
		al.add(sc.next());
		}

		System.out.println("Array list before Swap:");
		for(Object x: al) {
		System.out.println(x);
		}
		// Swapping
		String temp = al.get(0);
		al.set(0, al.get(2));
		al.set(2, temp);

		System.out.println("Array list after Swap:");
		for(Object x: al) {
		System.out.println(x);
		}
		sc.close();
		}
}
