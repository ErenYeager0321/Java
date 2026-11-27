package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class P7_Difference {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size Of SET 1");
		int n = sc.nextInt();
		
		HashSet<Integer> hs = new HashSet<Integer>();
		
		System.out.println("Enter Data");
		for (int i = 0; i < n; i++) {
			hs.add(sc.nextInt());
		}
		
		System.out.println("Enter Size Of SET 2");
		int m = sc.nextInt();
		
		HashSet<Integer> hs1 = new HashSet<Integer>();
//		hs1.addAll(hs);
		
		System.out.println("Enter Data");
		for (int i = 0; i < m; i++) {
			hs1.add(sc.nextInt());
		}
		
		// Difference of Two HashSets
		HashSet<Integer> hs2 = new HashSet<Integer>(hs);
		hs2.removeAll(hs1);
		if(hs2.isEmpty()) {
			System.out.println("No Difference");
		}else {
			System.out.println(hs2);
		}
		sc.close();
		/*
		 	Enter Size Of SET 1
			3
			Enter Data
			1
			2
			3
			Enter Size Of SET 2
			3
			Enter Data
			4
			5
			6
			[1, 2, 3]
		 */
	}
}
