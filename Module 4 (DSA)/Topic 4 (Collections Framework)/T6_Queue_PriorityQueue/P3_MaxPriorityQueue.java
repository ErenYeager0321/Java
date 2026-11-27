package T6_Queue_PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

/*
 Task:
Create a program that manages a list of task priorities using Java Generics with PriorityQueue as a max-
priority queue. Your program should:
1. Read an integer n representing the number of initial tasks.
2. Read n integers from the user, each representing a task's priority.
3. Read another integer representing a new task's priority to add to the queue.
4. Remove the highest-priority task from the queue.
5. Print the updated queue of task priorities in order of priority.
 */
public class P3_MaxPriorityQueue {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Queue Size");
		int n = sc.nextInt();
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		System.out.println("Enter Queue Elements");
		for(int i=0; i<n; i++) {
			pq.add(sc.nextInt());
		}	
		System.out.println("Enter Another Element");
		pq.add(sc.nextInt());

		System.out.println("Updated Priority Queue of Task Priorities:");
		PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());
		pq1.addAll(pq);
		pq1.remove();// Removes The Highest Priority Element
		while(!pq1.isEmpty()) {// Reversing The Sorted Array using ReverseOrder()
			System.out.print(pq1.poll() + " ");//
		}
		sc.close();
	}
}
