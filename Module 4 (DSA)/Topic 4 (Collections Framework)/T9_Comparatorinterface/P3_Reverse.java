package T9_Comparatorinterface;

import java.util.*;

class Demo2 {
	int j;
	
	public Demo2(int j) {
		this.j = j;
	}
	@Override
	public String toString() {
		return String.valueOf(j);
	}
}

public class P3_Reverse {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Create an ArrayList to store integers
		// TODO: Read the number of integers
		// TODO: Add integers to the ArrayList
		// TODO: Sort the list in descending order using Comparator
		// TODO: Print the sorted list
		System.out.println("Enter No. Of Integers");
		int n = sc.nextInt();
		sc.nextLine();
		ArrayList<Demo2> al = new ArrayList<Demo2>();
		System.out.println("Enter Integer Value ");
		for (int i = 0; i < n; i++) {
			int value = sc.nextInt();
			al.add(new Demo2(value));
		}

		// Descending order comparator
		Comparator<Demo2> descComparator = new Comparator<Demo2>() {
		@Override
		public int compare(Demo2 o1, Demo2 o2) {
			return Integer.compare(o2.j, o1.j);
		}
	};

		Collections.sort(al, descComparator);

		System.out.println("Integers sorted in descending order:");
		for (Demo2 d : al) {
			System.out.print(d + " ");
		}
		sc.close();
	}
}
