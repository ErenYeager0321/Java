package T6_Queue_ArrayDeque;

public class T1_Operations {
/*
Method			Meaning
add()			Adds element at the end
addFirst()		Adds element at the beginning

addLast()		Adds element at the end
peekFirst()		Views first element
peekLast()		Views last element
pollFirst()		Removes first element
pollLast()		Removes last element
 
1. Adding Elements
 * Method: addFirst(E element) or addLast(E element)
 * Purpose: Adds an element to either the front or the back of the deque.
 
2. Removing Elements
* Method: removeFirst() or removeLast()
* Purpose: Removes and returns an element from either the front or the back of the deque. 

taskList.addLast("Write Code");
taskList.addLast("Test Code");
taskList.addFirst("Fix Urgent Bug");
// Complete the most urgent task first
String urgentTask = taskList.removeFirst();
System.out.println(urgentTask + " has been completed.");
System.out.println("Updated Task List: " + taskList);
Output:
Fix Urgent Bug has been completed.
Updated Task List: [Write Code, Test Code]

3. Peek (Viewing Elements Without Removing)
* Method: peekFirst() or peekLast()
* Purpose: Views, but does not remove, the element at either end of the deque.

taskList.addLast("Write Code");
taskList.addLast("Test Code");
// Peek at the next task to be done
String nextTask = taskList.peekFirst();
System.out.println("Next task: " + nextTask);
Output:
Next task: Write Code
Task List remains: [Write Code, Test Code]

Q1. What happens if you use removeFirst() on an empty ArrayDeque?
Answer:
If the deque is empty and you call removeFirst(), Java will throw an error.
To avoid this, it's better to use pollFirst() — it will safely return null instead of crashing.
 */
}
