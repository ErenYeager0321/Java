package T6_Queue_PriorityQueue;

import java.util.PriorityQueue;
import java.util.Scanner;

public class P2_Count {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of initial tasks (n)
		// TODO: Create a PriorityQueue to store task priorities
		// TODO: Read and add n task priorities to the PriorityQueue
		// TODO: Read the new task priority to insert
		// TODO: Add the new task priority to the PriorityQueue
		// TODO: Count the number of elements in the PriorityQueue
		// TODO: Print the count of elements
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		int n = sc.nextInt();
		System.out.println("Enter Elements Of Queue");
		for(int i=0; i<n; i++) {
			pq.add(sc.nextInt());
		}

//		pq.add(sc.nextInt());
		System.out.println("Number of elements in the Priority Queue: " + pq.size());
		sc.close();
		}
}
