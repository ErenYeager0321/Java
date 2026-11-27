package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class P6_Union_Intersection_Difference {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Read number of products in Electronics
		System.out.println("Enter number of products in Electronics");
		int n1 = sc.nextInt();
		sc.nextLine();
		TreeSet<String> electronics = new TreeSet<>();
		
		System.out.println("Enter Electronic Products");
		// Array Of String
		String[] eProducts = sc.nextLine().split(" ");
		for (String product : eProducts) {
			electronics.add(product);
		}
		
		// Read number of products in Home Appliances
		System.out.println("Enter number of products in Home");
		int n2 = sc.nextInt();
		sc.nextLine();
		TreeSet<String> home = new TreeSet<>();
		
		System.out.println("Enter Home Products");
		// Array Of String
		String[] hProducts = sc.nextLine().split(" ");
		for (String product : hProducts) {
			home.add(product);
		}
		
		// UNION Print Both Home And Elctronics Products
		TreeSet<String> union = new TreeSet<>(electronics);// Adding Elec Directly Using Constructor
		
		// **Adding Home In elctronics
		union.addAll(home);
		
		if (union.isEmpty()) {
			System.out.println("NO PRODUCTS");
		} 
		else {
			for (String p : union) {
				System.out.print(p + " ");
			}
			System.out.println();
		}
		
		// INTERSECTION
		TreeSet<String> intersection = new TreeSet<>(electronics);// Adding Elec Directly Using Constructor
		
		// **Finding Common Products In Both
		intersection.retainAll(home);// retainAll() is a method of the Collection interface in Java. It keeps only the common elements between
//		two collections and removes all other elements.
		
		if (intersection.isEmpty()) {
			System.out.println("NO PRODUCTS");
		} 
		else {
			for (String p : intersection) {
				System.out.print(p + " ");
			}
			System.out.println();
		}
		
		// DIFFERENCE (Electronics - Home)
		TreeSet<String> difference = new TreeSet<>(electronics);
		
		// **Removing Home Products From Electronics Afteraddinng in Union
		difference.removeAll(home);
		
		if (difference.isEmpty()) {
			System.out.println("NO PRODUCTS");
		} 
		else {
			for (String p : difference) {
				System.out.print(p + " ");
			}
			System.out.println();
		}
		sc.close();
	}
}
