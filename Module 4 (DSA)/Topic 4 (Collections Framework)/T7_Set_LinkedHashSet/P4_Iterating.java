package T7_Set_LinkedHashSet;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class P4_Iterating {
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of attendees (n)
		// TODO: Create a LinkedHashSet to store attendee names

		// TODO: Add attendee names to the LinkedHashSet
		// TODO: Iterate through the LinkedHashSet using different methods
		int n = sc.nextInt();
		LinkedHashSet<String> set = new LinkedHashSet<>();

		for (int i = 0; i < n; i++) {
			set.add(sc.next());
		}

		System.out.println("Iterating using for-each loop:");
		for (String x : set) {
			System.out.println(x);
		}

		System.out.println("Iterating using an Iterator:");
		Iterator itr = set.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		sc.close();
	}
}
