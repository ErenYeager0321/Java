package T8_Practice;

import java.util.Scanner;

public class P3_FindMaximum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int[] arr = new int[sc.nextInt()];
		
		System.out.println("Enter Array Elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.print("Array: [");
		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i]);
			if(i != arr.length-1) {
			System.out.print(", ");
			}
		}
		System.out.println("]");
/*Algorithm
• max stores the largest element found so far.
• min stores the smallest element found so far.
• Initially, both are assigned the first element of the array.
Why? Because we need a starting value to compare the remaining elements.

Step 2: Traverse the array
for (int i = 0; i < arr.length; i++)
This loop visits every element of the array, one by one.

Step 3: Find maximum
if (arr[i] > max) {
    max = arr[i];
}
If the current element is greater than max, update max.
In simple words: Agar current element maximum se bada hai, toh maximum ko update kar do.

Step 4: Find minimum
if (arr[i] < min) {
    min = arr[i];
}
If the current element is smaller than min, update min.
In simple words: Agar current element minimum se chhota hai, toh minimum ko update kar do.
*/
		int max = arr[0];
		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Maximum No. in Array :"+max);
		System.out.println("Minimum No. in Array :"+min);
		sc.close();
	}
}
