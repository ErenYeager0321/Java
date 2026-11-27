package T7_Set_LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class P3_Contains {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of attendees (n)
		// TODO: Create a LinkedHashSet to store unique attendee names

		// TODO: Add attendee names to the LinkedHashSet
		// TODO: Read the name to check for existence in the set

		// TODO: Check if the attendee exists and print the result
		int n = sc.nextInt();

		LinkedHashSet<String> set = new LinkedHashSet<>();

		for (int i = 0; i < n; i++) {
		set.add(sc.next());
		}

		if(set.contains(sc.next())) {
			System.out.println("Exists");
		} else {
			System.out.println("Does not exist");
		}
		sc.close();
	}
}
