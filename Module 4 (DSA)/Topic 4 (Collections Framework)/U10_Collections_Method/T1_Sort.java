package U10_Collections_Method;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/*
 Key Point:
• The Collections.sort() method sorts a list in ascending order by default.
• You can provide a Comparator to change the order, such as descending.
• It modifies the original list and doesn't create a new one.

Quick Recap:
• Collections.sort() sorts the elements in ascending order by default.
• Use Comparator.reverseOrder() to sort in descending order.

Task:
Let's simulate a scenario where a user inputs five student marks. We'll use the Collections.sort()
method to sort them in descending order and print the result.

Sample Input:
92
85
76
88
95
Sample Output:
Sorted marks (Descending): [95, 92, 88, 85, 76]
 */
public class T1_Sort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 5;
		ArrayList<Integer> marks = new ArrayList<>();

		// TODO: Collect 5 student marks as input
		// TODO: Sort the marks in descending order
		// TODO: Print the sorted marks
		System.out.println("Enter Int Data");
		for(int i=0; i<n; i++) {
			marks.add(sc.nextInt());
		}
		// This SortIn Descending Order For Ascending Remove revs
//		Collections.sort(marks, Comparator.reverseOrder());
		Collections.sort(marks);// For Ascending
		System.out.println("Sorted marks (Descending): "+marks);
		sc.close();
	}
}
