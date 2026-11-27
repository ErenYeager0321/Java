package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class P2_RemoveDuplicates {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of elements in the array (n)
		// TODO: Create a HashSet to store unique elements
		// TODO: Add the array elements to the HashSet

		// TODO: Print the unique elements in any order
		System.out.println("Enter Size");
		int n = sc.nextInt();
		HashSet<Integer> hs = new HashSet<>();
		for(int i=0; i<n; i++) {
			hs.add(sc.nextInt());
		}
		for(int x: hs)
			System.out.print(x + " ");
		sc.close();
	}
}
