package T8_Practice;

import java.util.Scanner;

// transpose - it means replacing Row elem to Col and Col elements to row
public class P7_TransposeOfMatrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Rows And Col");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[][] arr = new int[n][m];
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
/*
 For example, if the original matrix has 2 rows and 3 columns, the new matrix 
 must have 3 rows and 2 columns.
 
2.for (int i = 0; i < arr.length; i++)
This loop travels through the rows of the original matrix.

Step 3: Main transpose logic
arr2[j][i] = arr[i][j];
This is the most important line.
Normally, when copying an array, we write:
arr2[i][j] = arr[i][j];

But in transpose, we exchange the row and column indexes:
arr2[j][i] = arr[i][j];

In simple words:
- Original row index i becomes the new column index.
- Original column index j becomes the new row index.
That's why you wrote j first and i second.
*/
		int[][] arr2 = new int[m][n];
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {// Copying Arr1 to Arr2
				arr2[j][i] = arr[i][j];// Here Arr2[j][i] ulta Likha hai Kyuki Transpose Ho rha hai yaha 
			}
		}
		
		System.out.println("Original Matrix: ");
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		
		System.out.println("Transpose of the Matrix: ");
		for(int i=0; i<arr2.length; i++) {
			for(int j=0; j<arr2[i].length; j++) {
			System.out.print(arr2[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();
	}
}
