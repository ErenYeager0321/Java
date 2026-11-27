package T9_Comparatorinterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/*
 Your Task:
1. Create a custom Comparator to sort strings in ascending order.
2. Use Collections.sort() with the custom Comparator.
3. Display the sorted list of strings.

Steps to Follow:
1. Input:
* First, read an integer n, representing the number of strings.
* Next, read n space-separated strings.

2. Output:
* Print the sorted list of strings in ascending order.
Sample Input:
3
banana
apple
cherry
Sample Output:
Strings sorted in ascending order:
apple
banana
cherry

 */

class Demo1 {
	String j;
	public Demo1(String j) {
		this.j = j;
	}
	@Override
	public String toString() {
		return j;
	}
}
public class P2_Ascending {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. Of Integers");
		int n = sc.nextInt();
		sc.nextLine();
		ArrayList<Demo1> al = new ArrayList<Demo1>();
		System.out.println("Enter Integer Value ");
		for (int i = 0; i < n; i++) {
			String value = sc.next();
			al.add(new Demo1(value));
		}

		// Descending order comparator
		Comparator<Demo1> descComparator = new Comparator<Demo1>() {
		public int compare(Demo1 o1, Demo1 o2) {
			return o1.j.compareTo(o2.j);// For Descending reverse the case
		}
	};

		Collections.sort(al, descComparator);

		System.out.println("Strings sorted in ascending order:");
		for (Demo1 d : al) {
			System.out.println(d);
		}
		sc.close();
	}
}
