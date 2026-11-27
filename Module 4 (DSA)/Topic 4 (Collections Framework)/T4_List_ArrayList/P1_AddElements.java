package T4_List_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class P1_AddElements {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println("Size: " + n);
		ArrayList al = new ArrayList(n);
		System.out.print("Elements: ");
		for (int i=0; i<n; i++) {
			al.add(sc.nextInt());
			System.out.print(al.get(i) + " ");
		}
		sc.close();
	}
}
