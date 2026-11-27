package T4_List_LinkeList;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class P3_GetFirstAndLast {
	public static void main(String[] args) {
		// TODO: Initialize the Scanner and LinkedList
		// TODO: Read the number of attendees (n)
		// TODO: Read n attendee names and add them to the LinkedList using addLast()
		// TODO: Use getFirst() to retrieve the first attendee without removing them
		// TODO: Use getLast() to retrieve the last attendee without removing them
		// TODO: Print the first attendee
		// TODO: Print the last attendee
		// TODO: Print the size of the LinkedList
		// TODO: Print all attendees in the LinkedList
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The LL Size");
		int n = sc.nextInt();
		sc.nextLine();
		
		LinkedList<String> ll = new LinkedList<>();
		System.out.println("Enter Value To Insert At Last");
		for (int i=0; i<n; i++) {
		ll.addLast(sc.nextLine());// jo pehle add kroge wo sbse pehle aa jayega
//		ll.addFirst(sc.nextLine());// jo pehle add kroge wo sbse last me aa jayega
		// For AddFirst Output			For AddLast Output
		/*
		First attendee: 4				First attendee: 1
		Last attendee: 1				Last attendee: 1
		Number of attendees: 4			Number of attendees: 4
		Attendees: 						Attendees: 
		[ 4 3 2 1 ]						[ 1 2 3 4 ]
		 */
		}

		System.out.println("First attendee: " + ll.getFirst());
		System.out.println("Last attendee: " + ll.getLast());
		System.out.println("Number of attendees: " + n);
		System.out.println("Attendees: ");

		Iterator<String> itr = ll.iterator();
		System.out.print("[ ");
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println("]");
		sc.close();
		}
}
