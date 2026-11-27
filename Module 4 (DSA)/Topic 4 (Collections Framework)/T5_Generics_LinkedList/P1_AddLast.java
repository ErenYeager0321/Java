package T5_Generics_LinkedList;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class P1_AddLast {
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of elements (n)
		// TODO: Create a LinkedList to store integers
		// TODO: Read and add n integers to the LinkedList
		// TODO: Read the element to append
		// TODO: Append the element to the end of the LinkedList
		// TODO: Print the updated LinkedList
		int n = sc.nextInt();
		LinkedList<Integer> ll = new LinkedList<>();

		for(int i=0; i<n; i++) {
		ll.add(sc.nextInt());
		}

		int n1 = sc.nextInt();
		ll.addLast(n1);

		System.out.println("Updated LinkedList:");
		Iterator itr = ll.iterator();
		while(itr.hasNext()) {
		System.out.print(itr.next()+ " ");
		}
		sc.close();
		}
}
