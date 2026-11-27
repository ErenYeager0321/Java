package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;

/*
 **Find the Longest Consecutive Sequence in an Array Using HashSet
Imagine you are analyzing daily temperature readings over a period of time. Some days have
consecutive temperature increases (e.g., 70, 71, 72), and you want to find the longest
consecutive increase in temperature. Similarly, in this problem, you are given an array of
integers, and your task is to find the longest consecutive sequence of integers in the array.

Task:
Write a program that finds the longest sequence of consecutive integers in an unsorted array.
The sequence must be made up of consecutive numbers (e.g., 1, 2, 3, 4).

Input Format:
1. The first input is an integer n (the number of elements in the array).
2. The second input is n space-separated integers representing the elements of the array.

Output Format:
• Print the length of the longest consecutive sequence in the array.
 */
public class P5_LongestSequence {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size");
		int n = sc.nextInt();
		
		HashSet<Integer> set = new HashSet<>();
		System.out.println("Enter Data");
		for (int i = 0; i < n; i++) {
			set.add(sc.nextInt());
		}
		/*
	1. What is a consecutive sequence?
	A consecutive sequence means numbers that come one after another without any gap.
	
	For example:
	Input:  [100, 4, 200, 1, 3, 2]
	
	
	Consecutive sequences:
	- 1, 2, 3, 4 → Length = 4
	- 100 → Length = 1
	- 200 → Length = 1
	Answer = 4
	
	*Checks whether the previous number exists in the set.
	set.contains(num - 1) checks if the previous number exists.
	! means NOT.
	
	So, this condition means:
	Start counting only when the current number is the beginning of a sequence.
	Example:
	num | num - 1 | Exists? | Start sequence?
	100 | 99 	  | No 		| Yes
	4 	| 3 	  | Yes 	| No
	200 | 199     | No 		| Yes
	1 	| 0       | No 		| Yes
	3 	| 2       | Yes 	| No
	2 	| 1       | Yes 	| No
		 */
		int maxLength = 0;
		for (int num : set) {
		// Only start if it's the beginning of a sequence
			if (!set.contains(num - 1)) {
				int currentNum = num;
				int currentLength = 1;
				
				while (set.contains(currentNum + 1)) {
					currentNum++;
					currentLength++;
					}
				
				maxLength = Math.max(maxLength, currentLength);
			}
		}
		System.out.println(maxLength);
		sc.close();
		/*
		 Sample Input:
		7
		100 4 200 1 3 2 101
		Sample Output:
		4
		 */
	}
}
