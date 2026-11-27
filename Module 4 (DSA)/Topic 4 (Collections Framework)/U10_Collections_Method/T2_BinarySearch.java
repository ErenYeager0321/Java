package U10_Collections_Method;

import java.util.*;
/*
 The Collections.binarySearch() Method in Java
The Collections.binarySearch() method is an efficient way to search for 
elements in a sorted list. It returns the index if the element is found. 
If not, it returns a negative value indicating the insertion point where 
the element would fit in the list. 

Key Point:
The list must be sorted before performing binary search.
Positive index if the element is found, negative value if not.

Quick Recap:
Use Collections.binarySearch() to search elements in sorted lists.
If found, it returns the index; if not, it returns a negative value 
indicating the insertion point.
 
 */
public class T2_BinarySearch {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<Integer> numbers = new ArrayList<>();

		// Collect 5 numbers from the user
		System.out.println("Enter 5 Int Data");
		for (int i = 0; i < 5; i++) {
			numbers.add(scanner.nextInt());
		}

		// Sort the numbers
		Collections.sort(numbers);

		// Ask user for a number to search
		int target = scanner.nextInt();

		// Perform binary search and print the result
		int index = Collections.binarySearch(numbers, target);
		if (index >= 0) {
		System.out.println("The number " + target + " is found at index " + index);
		} else {
		System.out.println("The number " + target + " is not found.");
		}
		scanner.close();
		}
}
