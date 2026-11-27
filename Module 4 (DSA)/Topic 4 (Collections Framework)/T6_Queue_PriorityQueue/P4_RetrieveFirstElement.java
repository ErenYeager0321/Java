package T6_Queue_PriorityQueue;

import java.util.PriorityQueue;
import java.util.Scanner;

public class P4_RetrieveFirstElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of initial support tickets (n)
		// TODO: Create a PriorityQueue to store ticket priorities
		// TODO: Read and add n ticket priorities to the PriorityQueue
		// TODO: Read the new ticket priority to insert
		// TODO: Add the new ticket priority to the PriorityQueue
		// TODO: Retrieve the first element from the PriorityQueue
		// TODO: Print the first element
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		int n = sc.nextInt();
		for(int i=0; i<n; i++) {
			pq.add(sc.nextInt());
		}

		pq.add(sc.nextInt());
		// pq.poll();
		System.out.println("First element in the Priority Queue: " +pq.poll());
		sc.close();
	}
}
