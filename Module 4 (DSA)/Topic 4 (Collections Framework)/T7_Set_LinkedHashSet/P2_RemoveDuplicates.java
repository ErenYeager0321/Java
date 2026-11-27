package T7_Set_LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class P2_RemoveDuplicates {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of elements in the array (n)
		// TODO: Create a LinkedHashSet to store unique elements while maintaining order

		// TODO: Add elements of the array to the LinkedHashSet
		// TODO: Print the elements of the LinkedHashSet in order of first occurrence
		int n = sc.nextInt();

		LinkedHashSet<Integer> set = new LinkedHashSet<>();

		for (int i = 0; i < n; i++) {
			set.add(sc.nextInt());
		}
		System.out.println("Array after removing duplicates:");
		
		for (int x : set) {
			System.out.print(x + " ");
		}
		sc.close();
	}
}
