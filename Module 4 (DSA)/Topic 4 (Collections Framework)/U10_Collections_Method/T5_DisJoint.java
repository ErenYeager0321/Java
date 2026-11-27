package U10_Collections_Method;

import java.util.*;

/*
Key Points:
Returns true if the collections have no elements in common.
Returns false if the collections share at least one element.

Quick Recap:
Use Collections.disjoint() to check if two lists are disjoint.
It returns true if there is no overlap, and false otherwise.

Task:
Write a program where the user inputs two groups of student names in one input field each, separated by spaces. The program will use Collections.disjoint() to determine if the two groups have any common students.
Sample Input:
Alice Bob Charlie
David Eve Frank
Sample Output:
true
 */
public class T5_DisJoint {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Read first group
		String group1Input = scanner.nextLine();
		ArrayList<String> group1 =
		new ArrayList<>(Arrays.asList(group1Input.split(" ")));

		// Read second group
		String group2Input = scanner.nextLine();
		ArrayList<String> group2 =
		new ArrayList<>(Arrays.asList(group2Input.split(" ")));

		// Check if disjoint
		boolean result = Collections.disjoint(group1, group2);

		System.out.println(result);

		scanner.close();
		}
}
