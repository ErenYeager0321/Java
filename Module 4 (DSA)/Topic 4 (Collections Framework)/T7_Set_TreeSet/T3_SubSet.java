package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class T3_SubSet {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of product prices (n)
		// TODO: Create a TreeSet to store product prices
		// TODO: Read and add n product prices to the TreeSet
		// TODO: Read the minPrice and maxPrice for the range query
		// TODO: Perform the range query using TreeSet's subSet() method
		// TODO: Print the product prices in the range, or "NO PRODUCTS" if none are found
		System.out.println("Enter Set Size");
		int n = sc.nextInt();
		TreeSet<Integer> set = new TreeSet<>();
		System.out.println("Enter Set Values");
		for (int i=0; i<n; i++) {
			set.add(sc.nextInt());
		}
		System.out.println("Enter Starting Index");
		int m1 = sc.nextInt();
		System.out.println("Enter Last Index");
		int m2 = sc.nextInt();
		
		TreeSet<Integer> range = (TreeSet<Integer>) 
		set.subSet(m1, m2);// It will Show Intermediate Values between Range

		if (range.isEmpty()) {
			System.out.println("NO PRODUCTS");
		} 
		else {
			for (int price : range) {
				System.out.print(price + " ");
			}
		}
		sc.close();
	}
}
