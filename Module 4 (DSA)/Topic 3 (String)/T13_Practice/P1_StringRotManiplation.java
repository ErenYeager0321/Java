package T13_Practice;

import java.util.Scanner;
/*
Sample Input:
HelloWorld
3
left
Sample Output:
Rotated String: loWorldHel

Sample Input:
HelloWorld
2
right
Sample Output:
Rotated String: IdHelloWor
*/
public class P1_StringRotManiplation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Take inputs
		String str = sc.nextLine();
		int n = sc.nextInt();
		sc.nextLine(); // consume leftover newline
		String direction = sc.nextLine().toLowerCase();

		sc.close();

		int len = str.length();
		n = n % len; // handle cases where n > length

		String rotated = "";
/*
String str = "abcdef";
Suppose n is 2 , For left
str.substring(n) - substring(2) returns the String starting from index 2 until the end(cdef).
str.substring(0, 2) - This returns characters from index 0 up to, but not including, index 2(ab).
rotated = str.substring(n) + str.substring(0, n);
rotated = "cdef" + "ab";
 
For Right
str.substring(len - n)
Here:
len = 6;
n = 2;
str.substring(6 - 2)
str.substring(4)
It returns the String starting from index 4(ef).
str.substring(0, len - n)
Here:
str.substring(0, 4)
It returns characters from index 0 to index 3
*/
		if (direction.equals("left")) {
			rotated = str.substring(n) + str.substring(0, n);
		} else if (direction.equals("right")) {
			rotated = str.substring(len - n) + str.substring(0, len - n);
		} else {
			System.out.println("Invalid direction! Use 'left' or 'right'.");
			return;
		}
		System.out.println("Rotated String: " + rotated);
		}
}
