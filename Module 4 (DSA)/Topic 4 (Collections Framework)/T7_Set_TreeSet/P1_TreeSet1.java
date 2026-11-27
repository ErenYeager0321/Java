package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class P1_TreeSet1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter No. Of Operations");
		int n = sc.nextInt(); // consume newline
		
		TreeSet<String> set = new TreeSet<>();
//		System.out.println("Enter Languages");
		for (int i = 0; i < n; i++) {
			String line = sc.nextLine();
			String[] parts = line.split(" ");
			String command = parts[0];
		switch (command) {
			//Add
			case "ADD":
				set.add(parts[1]);
			break;
			
			//Remove
			case "REMOVE":
				set.remove(parts[1]);
			break;
			
			//Check
			case "CHECK":
			if (set.contains(parts[1])) {
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}
			break;
			
			//First Elem
			case "FIRST":
			if (set.isEmpty()) {
				System.out.println("NO LANGUAGES");
			} else {
				System.out.println(set.first());
			}
			break;
			
			//Last Elem
			case "LAST":
			if (set.isEmpty()) {
				System.out.println("NO LANGUAGES");
			} else {
				System.out.println(set.last());
			}
			break;
			
			
			case "PRINT":
			if (set.isEmpty()) {
				System.out.println("NO LANGUAGES");
			} 
			else {
				for (String lang : set) {
					System.out.print("Set :"+lang + " ");
				}
					System.out.println();
				}
				break;
			}
		}
		sc.close();
	}
}
