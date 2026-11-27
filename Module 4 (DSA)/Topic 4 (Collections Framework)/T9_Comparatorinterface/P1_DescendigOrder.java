package T9_Comparatorinterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

//Sort Integers In Descending Order
class Demo{
	int j;
	public Demo(int j) {
		this.j = j;
	}
	
	public String toString() {
		return String.valueOf(j);
	}
}

public class P1_DescendigOrder {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of integers (n)
		// TODO: Create an ArrayList to store the integers
		// TODO: Add integers to the ArrayList
		// TODO: Sort the list using a custom Comparator
		int n = sc.nextInt();
		sc.nextLine();
		ArrayList<Demo> al = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			int value = sc.nextInt();
			al.add(new Demo(value));
			}
		// Descending order comparator
		Comparator<Demo> descComparator = new Comparator<Demo>() {
		public int compare(Demo o1, Demo o2) {
			return Integer.compare(o2.j, o1.j);
			}
		};
		
		Collections.sort(al, descComparator);
		System.out.println("Integers sorted in descending order:");
		for (Demo d : al) {
			System.out.print(d + " ");
		}
		sc.close();
	}
}
