package U10_Collections_Method;

import java.util.*;

/*
 * Reverse Order Of Insertion
 
Key Points:
It modifies the original list directly without creating a new one.
Works with any type of list, including lists of strings, integers, or custom objects.

Quick Recap:
Use Collections.reverse() to invert the order of elements in a list.
It operates in-place, modifying the original list. 

Task:
Let's create a scenario where a user inputs five city names. We'll reverse
the order using Collections.reverse() and print the reversed list.

Sample Input:
Mumbai
Delhi
Chennai
Kolkata
Bangalore
Sample Output:
Bangalore, Kolkata, Chennai, Delhi, Mumbai
 */
public class T3_Reversing {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<String> cities = new ArrayList<>();

		// Collect 5 city names from the user

		for (int i = 0; i < 5; i++) {
			cities.add(scanner.nextLine());
		}

		// Reverse the list
		Collections.reverse(cities);

		// Print the reversed list
		printList(cities);

		scanner.close();
		}

		// Helper method to print the list in the required format
		public static void printList(ArrayList<String> list) {
		for (int i = 0; i < list.size(); i++) {
			System.out.print(list.get(i).trim()); // Trim spaces from each element
			if (i < list.size() - 1) {
				System.out.print(", ");
			}
		}
		System.out.println(); // Move to the next line after printing
	}
}
