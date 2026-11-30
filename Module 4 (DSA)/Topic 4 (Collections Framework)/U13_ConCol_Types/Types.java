package U13_ConCol_Types;
/*
*3. Types of Concurrent Collections
Java provides several concurrent collection classes.

Concurrent Collections
1. Concurrent Map
- ConcurrentHashMap

2. Concurrent Lists / Queues
• CopyOnWriteArrayList
• ConcurrentLinkedQueue
• ConcurrentLinkedDeque

3. Blocking Queues
• ArrayBlockingQueue
• LinkedBlockingQueue
• PriorityBlockingQueue
• DelayQueue

4. Concurrent Set
• CopyOnWriteArraySet
• ConcurrentSkipListSet

Collection 				Type 						Main feature
ConcurrentHashMap 		Map 			Thread-safe key-value storage
CopyOnWriteArrayList 	List 			Creates a copy during modification
CopyOnWriteArraySet 	Set 			Thread-safe unique elements
ConcurrentLinkedQueue 	Queue 			Non-blocking FIFO
ConcurrentLinkedDeque 	Deque 			Non-blocking double-ended queue
ArrayBlockingQueue 		Blocking Queue 	Fixed capacity
LinkedBlockingQueue 	Blocking Queue 	Linked-node implementation
PriorityBlockingQueue 	Blocking Queue 	Priority-based ordering
DelayQueue 				Blocking Queue 	Time-based availability
SynchronousQueue 		Blocking Queue 	Direct thread-to-thread transfer
LinkedTransferQueue 	Transfer Queue 	Supports direct transfer
ConcurrentSkipListSet 	Sorted Set 		Thread-safe sorted unique elements
ConcurrentSkipListMap 	Sorted Map 		Thread-safe sorted key-value pairs
 */
public class Types {
	public static void main(String[] args) {
/*	
*HAshMap
*1.ConCurrent Hash Map
 	  
* Important points:
• Thread-safe.(Not When Multiple Threads Present ) 
• Allows multiple threads to access it.
• Does not allow null keys or null values.
• Better concurrency than synchronizing the entire HashMap.
 
  ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
		 map.put(1, "Amit");
		 map.put(2, "Rahul");
		 map.put(3, "Devesh");
		 System.out.println(map);
		 System.out.println(map.get(1));
Output - {1=Amit, 2=Rahul, 3=Devesh}
		Amit
Important methods:
1.put()
Add key-value pair

2.get()
Get value using key

3.remove()
Remove an entry

4.containsKey()
Check whether key exists

5.putIfAbsent()
Add only if key is absent
Remember: ConcurrentHashMap does not allow null keys or null values.
	
*List	
*A.CopyOnWriteArrayList

*It is a thread-safe version of ArrayList.
*Its working is interesting.
**Whenever a thread modifies the list (add, remove, etc.), Java creates a new copy of the
 underlying array.
*Other threads can continue reading the old array.

public class Main {
	public static void main(String[] args) {
	CopyOnWriteArrayList<String> list =
	new CopyOnWriteArrayList<>();

	list.add("Java");
	list.add("Python");
	list.add("C++");

		for (String s : list) {
			System.out.println(s);
		}
	}
}
Output:
Java
Python
C++

Real-life example: An application where thousands of users frequently read a list of available courses, but
administrators update the list occasionally.

Important points:
• Thread-safe.
• Good for frequent reading and infrequent modifications.
• Modifications create a new underlying array.
• Uses more memory when modifications are freq t.


*Set
*A. CopyOnWriteArraySet
Set Interface
It is a thread-safe alternative to HashSet.
It stores unique elements and does not allow duplicates.
Example:
public class Main {
	public static void main(String[] args) {
	CopyOnWriteArraySet<String> set =
	new CopyOnWriteArraySet<>();
	set.add("Java");
	set.add("Python");
	set.add("Java");
	set.add("C++");
	System.out.println(set);
	set.remove("Python");
	System.out.println(set);
	System.out.println(set.contains("Java"));
	}
}
Output:
</> Plain text
[Java, Python, C++]
[Java, C++]
true
Why did Java appear only once?
Because Set does not allow duplicate elements.
Real-life example: Maintaining a unique list of registered users or available programming languages.
	
*ConCurrent Sorted Collections 	
B. ConcurrentSkipListSet
Sorted Set
*It is a thread-safe version of a sorted Set.
It:
* Stores unique elements.
* Maintains ascending sorted order by default.
* Does not allow duplicates.
* Supports concurrent operations.
Example:
public class Main {
	public static void main(String[] args) {
	ConcurrentSkipListSet<Integer> set =
	new ConcurrentSkipListSet<>();
	set.add(50);
	set.add(10);
	set.add(30);
	set.add(20);
	set.add(10);
	System.out.println(set);
	System.out.println("First: " + set.first());
	System.out.println("Last: " + set.last());
	set.remove(30);
	System.out.println(set);
	}
}
Output:
</> Plain text
[10, 20, 30, 50]
First: 10
Last: 50
[10, 20, 50]
Real-life example: Maintaining a sorted list of live player scores in an online game.
	
*C. ConcurrentSkipListMap
*It is a thread-safe sorted Map.
*It stores key-value pairs in ascending order of keys by default.
Example:
public class Main {
	public static void main(String[] args) {
	ConcurrentSkipListMap<Integer, String> map =
	new ConcurrentSkipListMap<>();
	
	map.put(103, "Devesh");
	map.put(101, "Anit");
	map.put(102, "Rahul");
	
	System.out.println(map);
	
	System.out.println("First Key: " + map.firstKey());
	System.out.println("Last Key: " + map.lastKey());
	}
}

Output:
</> Plain text
(101-Anit, 102-Rahul, 103-Devesh)
First Key: 101
Last Key: 103

Real-life example: Maintaining employee records sorted by employee ID while multiple threads access the
records.
	
*Queue	
*3. ConcurrentLinkedQueue
	
*It is a thread-safe Queue that follows FIFO (First In First Out).
*It is useful when multiple threads add and remove elements simultaneously.
Example:
public class Main {
	public static void main(String[] args) {
	ConcurrentLinkedQueue<Integer> q =
	new ConcurrentLinkedQueue<>();
	q.add(10);
	q.add(20);
	q.add(30);
	System.out.println(q);
	System.out.println(q.poll());Remove
	System.out.println(q);
	}
}
Output:
</> Plain text
[10, 20, 30]
10
[20, 30]
Important points:
• Thread-safe.
• Follows FIFO.
• Does not allow null elements.
• Non-blocking queue.
	
*4. ConcurrentLinkedDeque
	Double-Ended Queue
*Deque means Double Ended Queue.
*We can insert and remove elements from both ends.
Example:
public class Main {
	public static void main(String[] args) {
	ConcurrentLinkedDeque<Integer> dq = new ConcurrentLinkedDeque<>();
	// Insert from both ends
	dq.addFirst(10);
	dq.addLast(20);
	dq.addFirst(5);
	dq.addLast(30);
	System.out.println(dq);
	// Remove from both ends
	dq.removeFirst();
	dq.removeLast();
	System.out.println(dq);
	}
} 
Output:
</> Plain text
[5, 10, 20, 30]
[10, 20]
	
*5. BlockingQueue
A BlockingQueue is a special queue that makes threads wait when necessary.
It is mainly used in the Producer-Consumer Problem.
* Producer: Produces or adds elements.
* Consumer: Takes or removes elements.
* Queue: Stores elements temporarily.

*A - ArrayBlockingQueue
*It is a bounded blocking queue based on an array.
Bounded means: It has a fixed capacity(new ArrayBlockingQueue<>(3);).
For example:
* If the queue is empty, the consumer waits until an element becomes available.
* If the queue is full, the producer waits until space becomes available.

public class Main {
	public static void main(String[] args)
	throws Exception {
	
	ArrayBlockingQueue<Integer> q =
	new ArrayBlockingQueue<>(3);
	
	q.put(10);
	q.put(20);
	q.put(30);
	
	System.out.println(q.take());
	System.out.println(q);
	}
}

Output:
Plain text
10
[20, 30]

Here:
* put() adds an element and waits if the queue is full.
* take() removes an element and waits if the queue is empty.

Real-life example: Food ordering system.
* Producer = Restaurant preparing food.
* Queue = Orders waiting.
* Consumer = Delivery person collecting orders.
	
*B. LinkedBlockingQueue
*It is a blocking queue based on linked nodes.
*Unlike ArrayBlockingQueue, it can have a configurable capacity.
**If we don't specify capacity, its theoretical maximum capacity is Integer.MAX_VALUE.
Example:
public class Main {
	public static void main(String[] args) throws InterruptedException {
	LinkedBlockingQueue<String> linkedBlockingQueue = new LinkedBlockingQueue<>();
	linkedBlockingQueue.put("Order 1");
	linkedBlockingQueue.put("Order 2");
	linkedBlockingQueue.put("Order 3");
	
	System.out.println("Queue: " + linkedBlockingQueue);
	System.out.println("Taken: " + linkedBlockingQueue.take());
	System.out.println("Taken: " + linkedBlockingQueue.take());
	System.out.println("Queue: " + linkedBlockingQueue);
	}
}
Output:
Queue: [Order 1, Order 2, Order 3]
Taken: Order 1
Taken: Order 2
Queue: [Order 3]
```
Real-life example: An online food delivery system where orders are stored until delivery workers collect them.

*C. PriorityBlockingQueue
Priority based queue
*It is a blocking queue that processes elements according to priority instead of insertion order.
By default, smaller numbers have higher priority when using integer natural ordering.
Example:
public class Main {
	public static void main(String[] args) {
	PriorityBlockingQueue<Integer> priorityBlockingQueue = new PriorityBlockingQueue<>();
	priorityBlockingQueue.put(5);
	priorityBlockingQueue.put(1);
	priorityBlockingQueue.put(3);
	priorityBlockingQueue.put(2);
	priorityBlockingQueue.put(4);
	
	System.out.println("Queue: " + priorityBlockingQueue);
	System.out.println("Taken: " + priorityBlockingQueue.take());
	System.out.println("Taken: " + priorityBlockingQueue.take());
	System.out.println("Queue: " + priorityBlockingQueue);
	}
}
Output:
Queue: [1, 2, 3, 5, 4]
Taken: 1
Taken: 2
Queue: [3, 5, 4]

Note: The queue's printed internal order is not necessarily fully sorted. Repeatedly removing elements gives priority order.
Real-life example: Hospital emergency management where patients with higher priority are treated first.
Important:
* Unbounded queue.
* Does not follow normal FIFO ordering.
* `take()` waits until the queue is empty.
	
	*/
	}
}
