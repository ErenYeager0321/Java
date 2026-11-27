package T4_List_LinkeList;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class P1_AddFirst {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		/*
	// TODO: Initialize the Scanner and LinkedList
	// TODO: Read the number of tasks (n)
	// TODO: Read n tasks and add them to the LinkedList using addFirst()
	// TODO: Print the size of the LinkedList
	// TODO: Print all tasks in the LinkedList
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The No. Of Values To Add");
		int n = sc.nextInt();
		sc.nextLine();
		
		System.out.println("No. Of Tasks "+n);
		
		LinkedList ll = new LinkedList();
		ll.addFirst(10);
		
		System.out.println("Enter Value To Insert At First");
		for (int i = 0; i < n; i++) {
			ll.addFirst(sc.nextInt());
		}
	
		Iterator i = ll.iterator();
		System.out.print("[");
		while(i.hasNext()) {
			System.out.print(i.next()+" ");
		}
		System.out.println("]");
		sc.close();
	
	
	
	}
}
