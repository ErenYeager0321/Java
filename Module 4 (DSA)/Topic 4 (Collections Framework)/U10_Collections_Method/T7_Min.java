package U10_Collections_Method;

import java.util.*;

/*
 *Key Points:
Collections.min() returns the smallest element from the collection based on natural ordering.
If the collection is empty, it throws NoSuchElementException.

*Quick Recap:
Use Collections.min() to find the smallest element in a collection.
Works with both numbers and strings based on their natural ordering.

*Task: Find the Minimum Score Among Students
Write a program where the user inputs multiple student scores (space-separated). The program will use
Collections.min() to determine the lowest score among the students.
Sample Input:
85 92 78 90 88
Sample Output:
78
 */
public class T7_Min {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Read entire line of scores
		String input = scanner.nextLine();

		// Split by space
		String[] parts = input.split(" ");

		ArrayList<Integer> scores = new ArrayList<>();

		// Convert to integers and add to list
		for (String s : parts) {
		scores.add(Integer.parseInt(s));
		}

		// Find maximum score
		int minScore = Collections.min(scores);

		System.out.println(minScore);

		scanner.close();
		}
}
