package U10_Collections_Method;

import java.util.*;

/*
 *Key Points:
Collections.max() returns the maximum element from the collection based on natural ordering.
If the collection is empty, it throws NoSuchElementException.

*Quick Recap:
Use Collections.max() to find the largest element in a collection.
It works with both numbers and strings based on their natural ordering.

*Task: Find the Maximum Score Among Students
Write a program where the user inputs multiple student scores (space-separated). The program will use Collections.max() to determine the highest score among the students.
Sample Input:
85 92 78 90 88
Sample Output:
92
 */
public class T6_Max {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Read all student names in one line
		String input = scanner.nextLine();
		String[] parts = input.split(" ");
		// Convert string into List
		ArrayList<Integer> names = new ArrayList<>();

		for (String s:parts) {
		names.add(Integer.parseInt(s));
		}

		// Count frequency
		int max = Collections.max(names);

		// Print result
		System.out.println(max);

		scanner.close();
		}
}
