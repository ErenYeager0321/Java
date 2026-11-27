package T6_Queue_PriorityQueue;

import java.util.PriorityQueue;
import java.util.Scanner;
/*
 Task:
Create a program that manages a dynamic list of task priorities using Java Generics with PriorityQueue. Your program should:
1. Read an integer n representing the number of initial tasks.
2. Read n integers from the user, each representing a task's priority.
3. Read another integer representing a new task's priority to add to the queue.
4. Remove the highest-priority task from the queue.
5. Print the updated queue of task priorities in order.
 */
public class P1_PriorityQueue {
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//1
		System.out.println("Enter The Queue Size");
		int n= sc.nextInt();
		
		@SuppressWarnings("rawtypes")
		PriorityQueue pq = new PriorityQueue(n);
		//2
		System.out.println("Enter Tasks");
		for (int i = 0; i < n; i++) {
			pq.offer(sc.nextInt());
		}
		
		//3 Read another integer representing a new task's priority to add to the queue.
		System.out.println("Take Another Task");
		pq.add(sc.nextInt());
		
		//4 Remove the highest-priority task from the queue.
		System.out.println("Removing The Highest Priority Task :"+pq.poll());
		// thid will remove the top/first element
		
		//5. Print the updated queue of task priorities in order
		System.out.println("Updated Queue :"+pq);
		//Updated Queue :[10, 20, 15]
		//Expected Output - Updated Queue :[10, 15, 20] in Ascending Order For thid
		PriorityQueue<Integer> pq1 = new PriorityQueue<Integer>(pq);
		System.out.println("Updated Sorted Queue :");
		System.out.print("[");
		while(!pq1.isEmpty()) {
			System.out.print(pq1.poll() + " ");// here we printing removed element not displaying queue 
		}
		System.out.println("]");
			sc.close();
		
	}
}
