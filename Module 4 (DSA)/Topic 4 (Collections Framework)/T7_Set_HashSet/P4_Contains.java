package T7_Set_HashSet;

import java.util.HashSet; 
import java.util.Scanner;
/*
 *Check if Two Arrays Contain the Same Elements Using HashSet
Imagine you are comparing two lists of items from two different inventories 
at a warehouse. You want to check whether both lists contain exactly the 
same items, regardless of the order or number of times each item appears. 
Using HashSet, you can quickly compare these two lists and determine if 
they contain the same unique elements.

Task:
Write a program that checks if two arrays contain exactly the same unique 
elements. The order of elements and duplicate occurrences do not matter—only 
the unique elements are compared. Use HashSet to remove duplicates and then 
check if the two sets are equal.

Input Format:
1. The first input is an integer n1 (the number of elements in the first array).
2. The second input is n1 space-separated integers representing the elements of the first array.
3. The third input is an integer n2 (the number of elements in the second array).
4. The fourth input is n2 space-separated integers representing the elements of the second array.

Output Format:
* Print "YES" if the two arrays contain the same unique elements, otherwise print "NO".
 */
public class P4_Contains {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of elements in the first array (n1)
		// TODO: Create a HashSet to store unique elements from the first array
		// TODO: Read the number of elements in the second array (n2)
		// TODO: Create a HashSet to store unique elements from the second array
		// TODO: Check if the two sets are equal
		int n = sc.nextInt();
		HashSet<Integer> hs = new HashSet<>();
		for(int i=0; i<n; i++) {
			hs.add(sc.nextInt());
		}

		int n1 = sc.nextInt();
		HashSet<Integer> hs1 = new HashSet<>();
		for(int i=0; i<n1; i++) {
			hs1.add(sc.nextInt());
		}

		if(hs.equals(hs1)) {
			System.out.println("YES");
		} else {
			System.out.println("NO");
			}
		sc.close();
	}
}
