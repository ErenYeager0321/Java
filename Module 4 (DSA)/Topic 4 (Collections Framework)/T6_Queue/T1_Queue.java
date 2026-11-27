package T6_Queue;
import java.util.*;
/*
Both do the same thing; they put the item at the end of the line.
• add() will give an error if the queue is full.
• offer() will just say "no" by returning false.

• poll() politely says, "Sorry, nothing left."
• remove() reacts strongly and throws an error.
*/
public class T1_Queue {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		Queue q = new LinkedList();
		q.add(10);// add will data no matter memory is available or not
		q.add(20); 
		q.add(30);
		q.add(40);
		q.offer(50);// it will add data only when memory is free 
		System.out.println( q);
	
		System.out.println(q.peek());//Only Dislays The 1st Element and Doesnot remove ,Retrieves, but does not remove, the head of this queue, or returns null if this queue is empty.
		System.out.println(q.poll());// Displays the 1st Element and Remove it
//		System.out.println(q.remove()); Both Will work Same here use Poll Or Remove Ur Choice 
		System.out.println(q);
		
		System.out.println(q.poll());
		System.out.println(q);
		
		System.out.println(q.poll());
		System.out.println(q);
		
		System.out.println(q.poll());
		System.out.println(q);
		
		System.out.println(q.remove());
		System.out.println(q);
		System.out.println(q.remove());
	}
}
