package T4_List_LinkeList;

import java.util.ArrayList;
import java.util.LinkedList;
/*
 Doubly-linked list implementation of the List and Deque interfaces. Implements all optional list operations, and permits all elements (including null ).
 
1. peek()
- Returns the first element of the LinkedList.
- Does not remove the element.
- Returns null if the LinkedList is empty.

2. poll()
- Returns the first element of the LinkedList.
- Removes the element from the LinkedList.
- Returns null if the LinkedList is empty.
		 
 */
public class T1_LinkedList {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		LinkedList ll = new  LinkedList();
		ll.add(100);
		ll.add(200);
		ll.add(300);
		ll.add(400);
		ll.add("Subaru");
		ll.add(3.147);
		System.out.println(ll);
		ll.addFirst(100);// it will add not replace 
		System.out.println(ll);
		ll.add(2, 150);// (index , value)
		System.out.println(ll);
		System.out.println(" ");
		

		System.out.println("Peek :"+ll.peek());
		System.out.println("Poll Display 1st Element And Removes it :"+ll.poll());
		System.out.println(ll);// Before Poll[100, 100, 150, 200, 300, 400, Subaru, 3.147]
//		After Poll[100, 150, 200, 300, 400, Subaru, 3.147]
		System.out.println("");
		
		ArrayList al = new ArrayList();
		al.add(9);		
		al.add(99);
		al.add(999);
		System.out.println("al->"+al);
		System.out.println("LL->"+ll);
		
		ll.addAll(al);// LL will get the elements of AL too
		System.out.println("LL With AL ->"+ll);
		
		ll.addAll(0, al);// it means Adding AL Elements In front
		System.out.println("LL With AL ->"+ll);
		
		System.out.println(al.containsAll(ll));//False
		System.out.println(ll.containsAll(al));//true
	
		System.out.println("");

		
		LinkedList stack = new LinkedList();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		stack.push(40);
		System.out.println("LL as Stack->"+stack);
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println("LL as Stack->"+stack);

		System.out.println("");
		LinkedList queue = new LinkedList();
		queue.add(9);
		queue.add(99);
		queue.add(999);
		queue.add(9999);
		System.out.println("LL As Queue->"+queue);
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		System.out.println(queue.remove());
	
	
	
	}
}
