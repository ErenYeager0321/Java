package T9_ComparabletInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class CustomString implements Comparable<CustomString> {
	private String str;
	
	// TODO: Implement constructor, compareTo, and other necessary methods
	public CustomString(String str) {
		super();
		this.str = str;
	}
	
	@Override
	public int compareTo(CustomString o) {
		// TODO Auto-generated method stub
		return o.str.compareTo(this.str);
	}
	
	public String toString() {
		return str;
	}
}

public class P3_ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of strings (n)
		// TODO: Create an ArrayList to store CustomString objects

		// TODO: Add CustomString objects to the ArrayList
		// TODO: Sort the list of CustomString objects in reverse alphabetical order
		int n = sc.nextInt();
		sc.nextLine();
		ArrayList<CustomString> al = new ArrayList<>();
		for(int i=0; i<n; i++) {
			String str = sc.next();
			al.add(new CustomString(str));
		}

		Collections.sort(al);
		System.out.println("Strings sorted in reverse alphabetical order:");
		for(CustomString x:al) {
			System.out.println(x);
		}
		sc.close();
	}
}
