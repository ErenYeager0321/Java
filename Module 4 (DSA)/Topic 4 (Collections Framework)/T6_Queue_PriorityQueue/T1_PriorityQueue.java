package T6_Queue_PriorityQueue;

import java.util.*;
//Its An PrioritQueue It Will Store Data On Priority Order Not In Ascending Order Nor In Order Of Insertin Like LL AL Ad
public class T1_PriorityQueue {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		PriorityQueue pq = new PriorityQueue();
		pq.add(100);
		pq.add(50);
		pq.add(150);
		pq.add(25);// 25 Has The Highest Priority Here , Smallest One Get Hoghest And LArget One Get Lowest
		pq.add(75);
		pq.add(125);
		pq.add(175);
	System.out.println(pq);// InOrderTraversing [25, 50, 125, 100, 75, 150, 175]
	/*
	 pq
			25  Level 0 1st this Will Be Printed
		50		125		1 then this
	 100  75 150   175    2 then this
	 */
	/* In Min Heap There Are 3 Approaches for Traversaing  
	1. InOrderTraversal - Print By Levels
	2. PostOrder
	3. PreOrder
	*/
	}
}
