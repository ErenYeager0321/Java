package T6_Queue_PriorityQueue;

public class About {
/* In Min Heap Parent Class Must Be Lesser Than ITs Child 
 *IMP Min Heap - 
What Is Inside a PriorityQueue?
Java's PriorityQueue is built using a special kind of structure called a 
min-heap. Don't worry — you don't need to understand complex math to get it. 
Just think of it as a smart list that always keeps the smallest 
(or most important) item at the top.

*What Exactly Is a Min-Heap?
Let's say you're running a help desk. Students walk in with different problems:
• One forgot their password
• One has a question about a course
• One can't log in at all
Clearly, the login issue is more urgent than a simple question. But what if 
the student with the question arrived first?
That's where the min-heap comes in. It helps Java serve the most important item first, even if it didn't arrive first. In simple terms, it's a way for Java to keep the "most urgent" item at the top — ready to be handled immediately. 
  
*Key points to remember:
• PriorityQueue uses a min-heap, a smart structure that keeps the most important item on top.
• You don't need to sort anything — Java does the work for you.
• Adding and removing tasks is quick, even when the list is large.
• By default, smaller values = higher priority — but you can change that if needed. 
  
*PriorityQueue in Java
A PriorityQueue is a type of Queue in Java in which elements are processed 
according to their priority, rather than the order in which they are inserted.
By default, Java PriorityQueue follows Ascending Order (Min Heap), meaning 
the smallest element gets the highest priority and comes out first. 
  
*How the PriorityQueue Works Behind the Scenes
When you use a PriorityQueue, you're not just working with a regular list. Java is doing a lot in the background — let's break it down step-by-step.
1. Adding a Task
When you add a new task to the queue:
• Java puts it in the next available spot in a hidden list
• It checks if the new task is more important than others above it
• If it is, it moves it up — this is often called bubbling up, but you don't need to remember the term
2. Removing a Task
When you remove the most important task:
• Java takes out the item at the top
• Then it moves the last item to the top spot temporarily
• It rechecks the order and moves that item down if needed, until everything is in the right place
You don't see any of this happening, but it ensures that the next "most important" item is always ready to go.
  
  
  
*Standard Definition:
A PriorityQueue is a special kind of queue in Java where each item has a 
priority, and the item with the highest (or lowest) priority is served first,
 not necessarily the one that came first.

Simple Explanation:
Think of a priority queue like a hospital emergency room. Patients are treated 
based on how serious their condition is — not by who came first. In a priority
queue, tasks are arranged by importance, so the most important task gets done
first.

Why Is Priority Queue Important?
In real-world situations, not all tasks are equal. Some things need immediate 
attention, while others can wait. A regular queue won't help much because it
only works by arrival time.

Priority Queue helps in:
• Managing tasks based on importance
• Making sure urgent jobs are done first
• Avoiding delays in critical operations
It brings more control and better decision-making to your program, especially 
when you're dealing with different levels of urgency.
 
1. What is a PriorityQueue in Java?
Answer:
A PriorityQueue is a special type of queue where each item has a level of 
importance, called priority. Instead of handling items in the order they 
were added, it handles the most important ones first. For example, in a 
hospital, serious patients are treated before minor ones — even if they 
arrived later.
 */
}
