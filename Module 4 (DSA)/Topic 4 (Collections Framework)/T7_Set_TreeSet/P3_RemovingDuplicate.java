package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class P3_RemovingDuplicate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of elements (n)
		// TODO: Create a TreeSet to store unique elements
		// TODO: Read and add n integers to the TreeSet
		// TODO: Print the unique elements in ascending order
		// TODO: If no elements, print "NO ELEMENTS"
		int n = sc.nextInt();
		sc.nextLine();
		TreeSet<Integer> set = new TreeSet<>();

		for (int i = 0; i < n; i++) {
			set.add(sc.nextInt());// Set Removes Duplicates In its OWN
		}

		for(Object x:set) {
			System.out.print(x+" ");
		}
		sc.close();
	}
}
