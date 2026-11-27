package T4_List_ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

/*Inserting Elements at a Specific Position using add(index, element)

Write a Java program that:
* Creates an ArrayList of strings.
* Asks the user to input several strings to add to the ArrayList.
* Asks the user for an index and a new string.
* Inserts the new string at the specified index using the add(index, element) method.
* Prints the updated ArrayList.
*/
public class P4_AddAtIndex {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int n = sc.nextInt();
		ArrayList a = new ArrayList(n);
		
		System.out.println("Enter Array Value :");
		for (int i = 0; i < n; i++) {
			a.add(sc.nextInt());
		}
		System.out.println("Enter Index And Value ");
		int m = sc.nextInt();
		int m1 = sc.nextInt();
		
		if( m >= 0 && m < n) {
			a.add(m, m1);
		}
		a.add(2,20);
		
		Iterator itr = a.iterator();
		System.out.print("[");
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println("]");
		sc.close();
	}
}
