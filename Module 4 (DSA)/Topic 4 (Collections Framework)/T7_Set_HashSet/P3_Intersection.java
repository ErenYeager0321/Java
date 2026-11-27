package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class P3_Intersection {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("-------SET 1-------");
		HashSet<Integer> hs = new HashSet<Integer>();
		System.out.println("Enter Size");
		int n = sc.nextInt();
		
		System.out.println("Enter Data Of Set1");
		for (int i = 0; i < n; i++) {
			hs.add(sc.nextInt());
		}
		
		System.out.println("-------SET 2-------");
		HashSet<Integer> hs1 = new HashSet<Integer>();// It Contains All the Data Of Set1
		System.out.println("Enter Size");
		int m = sc.nextInt();
		
		System.out.println("Enter Data Of Set1");
		for (int i = 0; i < m; i++) {
			hs1.add(sc.nextInt());
		}
		/* Suppose Input
		 hs  = [10, 20, 30, 40, 50]
		 hs1 = [30, 40, 60, 70, 80]
		 
	retainAll will Checks which elements of hs2 are also present in hs1.
		- 10 → Not present, removed.
		- 20 → Not present, removed.
		- 30 → Present, retained.
		- 40 → Present, retained.
		- 50 → Not present, removed.
		 */
		HashSet<Integer> hs2 = new HashSet<Integer>(hs);// It Contains All the Data Of Set1
		hs2.retainAll(hs1);/* retainAll() is a method of the Collection interface in Java. It keeps only the common elements between
		 					  two collections and removes all other elements. */
		
		if(hs2.isEmpty()) {
				System.out.println("No Difference");
		}
		else {
			for (Integer i : hs2) {
				System.out.println(i);
			}
		}
		sc.close();
	}
}
