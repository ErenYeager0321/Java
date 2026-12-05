package T8_Practice;

import java.util.Scanner;
/*
* We using the Two-Pointer / Swapping Technique to reverse an array.
* There are three important statements.
Step 1: rev = arr[i];
This stores the current left-side element in a temporary variable.
Step 2: arr[i] = arr[(n-1)-i];
This copies the right-side element into the left-side position.
Step 3: arr[(n-1)-i] = rev;
This puts the previously saved left-side element into the right-side position.
 */
public class P2_ReversedArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int n = sc.nextInt();
		int []arr = new int[n];
		
		System.out.print("Original array: [ " );
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
			System.out.print(arr[i]);
			if(i!=arr.length-1) {
			System.out.print(", ");
			}
		}System.out.println(" ]");
		
		int rev;
		System.out.print("Reversed array: [");
		for(int i=0; i<arr.length/2; i++) {
			rev = arr[i];// Ex. rev = arr[0]; So: rev = 10 suppose length is 5(n) 
			arr[i] = arr[(n-1)-i];// then here arr[0] = arr[4]; So index 0 becomes 50. arr[0] = arr[(5-1)-0] means arr[4] it means arr[index 4] value will be given to arr[index 0]
			arr[(n-1)-i] = rev;//Now arr[4] = rev; then after taking arr[4] value in arr[0] , that value will be gone to arr[0]. and arr[4] will be goes to arr[0]
/*
After first swap
Array  50 20 30 40 10
(index)0  1  2  3  4
10 and 50 swapped
*/
		}

		for(int i=0; i<n; i++) {
			System.out.print(arr[i]);
			if(i != n-1) {
			System.out.print(", ");
			}
		}
		
		System.out.print("]");
		sc.close();
	}
}
