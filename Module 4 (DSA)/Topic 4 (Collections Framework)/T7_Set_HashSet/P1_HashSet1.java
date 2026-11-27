package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class P1_HashSet1 {
	@SuppressWarnings({ "rawtypes", "unchecked", "resource" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashSet hs =  new HashSet();
		System.out.println("Enter Size");
		int n =  sc.nextInt();
		
		System.out.println("Enter Employes ID");
		for (int i = 0; i < n; i++) {
			hs.add(sc.nextInt());
		}
		
		String operation = sc.next();
		if (operation.equalsIgnoreCase("ADD")) {
			int id = sc.nextInt();
			hs.add(id);
			System.out.println(hs);
		} 
		else if (operation.equalsIgnoreCase("REMOVE")) {
			int id = sc.nextInt();
			hs.remove(id);
			System.out.println(hs);
		} 
		else if (operation.equalsIgnoreCase("CHECK")) {
			int id = sc.nextInt();
			if (hs.contains(id)) {
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}
		} 
		else if (operation.equalsIgnoreCase("PRINT")) {
			if (hs.isEmpty()) {
				System.out.println("EMPTY");
			} else {
				System.out.println(hs);
			}
		} 
		else if (operation.equalsIgnoreCase("STOP")) {
			return;
			} else {
				System.out.println("Invalid operation!");
			}
		sc.close();
	}
}
