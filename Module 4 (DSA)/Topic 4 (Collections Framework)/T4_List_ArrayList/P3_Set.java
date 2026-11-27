package T4_List_ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

/*
 * Updating Elements Using set(index, element)
Write a Java program that:
• Creates an ArrayList of integers.
• Reads a series of integers from the user to populate the ArrayList.
• Reads an index and a new value from the user.
• Replaces the element at the specified index with the new value using the set(index,
element) method.
• Prints the updated ArrayList.
 */
public class P3_Set {
	@SuppressWarnings({ "rawtypes" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Array Size");
		int n = sc.nextInt();
		ArrayList<Integer> al = new ArrayList<>(n);
		
		System.out.println("Enter Elements in Array :");
		for (int i = 0; i < n; i++) {
			al.add(sc.nextInt());
		}
		
		// Take index(m) and Value(m1)
//		int m = sc.nextInt();
//		int m1 = sc.nextInt();
		
//		if (m >= 0 && m < al.size()) {
//			al.set(m, m1); // update at index m, set will replace the value at given index
//		}
		al.set(2, 20);// we can directly give values
		
		// Traverse Using Iterator
		Iterator i = al.iterator();
		System.out.println("Updated Array :");
		System.out.print("[ ");
		while(i.hasNext()) {
			System.out.print(i.next()+" ");
		}
		System.out.println("]");
		sc.close();
	}
}
