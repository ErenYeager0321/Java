package T11_Practice;

import java.util.Scanner;

public class P7_CapitalizeFirstWord {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s[] = sc.nextLine().trim().split(" ");
/*
*.split(" ")
Breaks the sentence into separate words using a space.
Example:
Java
String s[] = "hello java programming".split(" ");
*/
		// Write your code here to process and capitalize each word
		for (int i=0; i<s.length; i++) {
/*
3. Loop through every word
for (int i = 0; i < s.length; i++) {
This loop runs for every word in the array.
If the sentence contains 3 words:
- i = 0 → hello
- i = 1 → java
- i = 2 → programming
s.length gives the total number of words. 
*/
			char arr[] = s[i].toCharArray();//Convert String into character array
			arr[0] = Character.toUpperCase(arr[0]);//arr[0] Represents the first character of the word.
			s[i] = new String(arr);//Convert character array back to String
		}
/*
After the loop, the array contains:
Hello
Java
Programming
String.join() combines all Strings using the separator provided.
The " " means one space between every word.
Result:
Hello Java Programming
 */
			String result = String.join(" ", s);
			System.out.println(result);
			sc.close();
		}
}
