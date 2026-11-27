package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class P6_Union {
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
		
		HashSet<Integer> hs1 = new HashSet<Integer>(hs);
//		hs1.addAll(hs);
		
		System.out.println("Enter Data");
		for (int i = 0; i < m; i++) {
			hs1.add(sc.nextInt());
		}
		
		// UNION Two HashSet
		HashSet<Integer> hs2 = new HashSet<Integer>(hs1);
//		hs2.addAll(hs1);
		System.out.println("UNION OF SET 1 And SET 2");
		System.out.println(hs2);
//		for (Integer i : hs2) {
//			System.out.print(i);
//		}
	sc.close();
	}
}
