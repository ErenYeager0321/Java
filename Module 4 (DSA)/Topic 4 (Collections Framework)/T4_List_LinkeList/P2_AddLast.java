package T4_List_LinkeList;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class P2_AddLast {
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) {
		// TODO: Initialize the Scanner and LinkedList
		// TODO: Read the number of customers (n)
		// TODO: Read n customer names and add them to the LinkedList using addLast()
		// TODO: Print the size of the LinkedList
		// TODO: Print all customer names in the LinkedList
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The No. Of Values To Add At Last");
		int n = sc.nextInt();
		sc.nextLine();
		
		LinkedList ll = new LinkedList();
		
		System.out.println("Enter Value To Insert At Last");
		for (int i=0; i<n; i++) {// jo pehle add kroge wo sbse pehle aa jayega
			ll.addLast(sc.nextLine());
		}

		System.out.println("Queue Size: " + n);
		System.out.println("Customers: ");

		Iterator<String> itr = ll.iterator();
		System.out.print("[ ");
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println("]");
		sc.close();
		}
}
