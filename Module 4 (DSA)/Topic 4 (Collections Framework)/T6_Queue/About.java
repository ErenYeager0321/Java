package T6_Queue;
/*
What Exactly is the Queue Interface?
Standard Definition:
The Queue interface is part of Java's Collections Framework. It represents a 
collection designed for holding elements prior to processing, typically in the 
order they were added.

Simple Explanation:
Think of a queue like a line outside a movie theatre. People come in one after 
another and get tickets in the same order. No one cuts the line, and the person 
who came first gets the ticket first. In programming, the Queue interface helps 
you create this kind of "first come, first served" behavior in your code.

Why Is the Queue Interface Important?
Queues are especially useful in situations where order matters. For example, if you're managing customer service tickets, food delivery orders, or tasks scheduled by an app, you want to make sure each request is processed in the correct order.
The Queue interface helps you build systems where:
• Items are added to the end of the line.
• Items are processed from the front.
• Everything moves forward in a clear and controlled manner.
It simplifies the logic for handling ordered tasks and avoids the confusion that might happen if requests were handled out of order.
 
 
 1. Enqueue (Adding Elements to the Queue)
To add something to a queue in Java, you can use either add() or offer().
Both do the same thing: they put the item at the end of the line.
• add() will give an error if the queue is full.
• offer() will just say "no" by returning false.

Example to remember:
It's like joining a line at a coffee shop. You go to the end of the line and wait for your turn. If the shop is too full, you might not get in
— that's what add() does. But if you try with offer(), it simply says, "Sorry, we're full," without crashing the program.
Example:

import java.util.LinkedList;
import java.util.Queue;
public class ServerRequestQueue {
	public static void main(String[] args) {
	// Create a Queue using LinkedList
	Queue<String> requestQueue = new LinkedList<>();
	// Enqueue requests into the server queue
	requestQueue.add("Request 1");
	requestQueue.add("Request 2");
	requestQueue.add("Request 3");
	System.out.println("Request Queue: " + requestQueue);
	}
}
Output:
Request Queue: [Request 1, Request 2, Request 3]

2. Dequeue (Removing Elements from the Queue)
	To take something out of a queue in Java, you can use remove() or poll().
	Both take out the first item in the line - the one that's been waiting the longest.
	• remove() gives an error if the queue is empty.
	• poll() quietly returns nothing (null) if there's nothing to remove.

Example to remember:
It's like waiting in line for a burger. When it's your turn, you get your order. But if you reach the front and the burgers are all gone:
• poll() politely says, "Sorry, nothing left."
• remove() reacts strongly and throws an error.
Example:

public class ServerRequestQueue {
	public static void main(String[] args) {
	Queue<String> requestQueue = new LinkedList<>();
	requestQueue.add("Request 1");
	requestQueue.add("Request 2");
	requestQueue.add("Request 3");
	// Dequeue the first request
	String firstRequest = requestQueue.poll();
	System.out.println(firstRequest + " has been processed.");
	System.out.println("Updated Request Queue: " + requestQueue);
	}
}
Output:
Request 1 has been processed. Updated Request Queue: [Request 2, Request 3]
 */
public class About {
	
}
