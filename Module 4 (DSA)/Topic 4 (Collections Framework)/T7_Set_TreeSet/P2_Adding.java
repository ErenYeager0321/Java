package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class P2_Adding {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TreeSet<Integer> ts = new TreeSet<Integer>();
		System.out.println("Enter Size");
		int n = sc.nextInt();
		
		System.out.println("Enter Marks To Add");
		for (int i = 0; i < n; i++) {
			ts.add(sc.nextInt());
		}
		System.out.println("Marks : "+ ts);
		System.out.println("Size Of Set : "+ ts.size());
		sc.close();
	}
}
