package T9_ComparabletInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Product implements Comparable<Product> {
	private String name;
	private double price;
	
	// TODO: Implement constructor, getters, and toString method
	public Product(String name, double price) {
		this.name = name;
		this.price = price;
	}
	
	
	
	public int compareTo(Product o) {
	if (this.price < o.price) {
		return -1;
	}
	else if (this.price > o.price) {
		return 1;
	}
	else return 0;
	}
	
	public String toString() {
		return "Product Name = " + name + ", price = " + price + "}";
	}
}

public class P5_SortingInAscendinng {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. Of Products");
		// TODO: Create an ArrayList to store Product objects
		// TODO: Read the number of products
		// TODO: Add Product objects to the ArrayList
		// TODO: Sort the products by price using Comparable
		// TODO: Print the sorted list of products
		int n = sc.nextInt();
		sc.nextLine();
		ArrayList<Product> al = new ArrayList<Product>();
		for (int i = 1; i <=n; i++) {
			System.out.println("Enter Product "+i+" Name And Price ");
			String name = sc.next();
			int price  = sc.nextInt();
			al.add(new Product(name , price));
		}
		
		Collections.sort(al);
		System.out.println("Products sorted by price:");
		for(Product x: al){
			System.out.println(x);
		}
		sc.close();
	}
}
