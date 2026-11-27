package U10_Collections_Method;

import java.util.*;

/*
 *Counts the Occurences
The Collections.frequency() method in Java is used to count the occurrences of a
specific element in a collection. It's useful when you need to determine how often an
element appears in a list, such as counting repeated items or tracking occurrences of
a value.

Key Points:
• If the element is not found, the method returns 0.
• Works with any type of collection, such as lists or sets.

Quick Recap:
• Use Collections.frequency() to count occurrences of a specific element in a list.
• If the element doesn't exist, it returns 0.

Task:
Create a program where a user inputs a list of student names. The program will then ask for a specific
name and use Collections.frequency() to count how often that name appears in the list.

Sample Input:
Alice Bob Alice Charlie David Alice
Alice
Sample Output:
3
 */
public class T4_Frequency {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// Read all student names in one line
		String input = scanner.nextLine();
		// Convert string into List
		ArrayList<String> names = new ArrayList<>(Arrays.asList(input.split(" ")));
		// Ask for student name to check
		String searchName = scanner.nextLine();
		// Count frequency
		int count = Collections.frequency(names, searchName);
		// Print result
		System.out.println(count);
		scanner.close();
		}
}
