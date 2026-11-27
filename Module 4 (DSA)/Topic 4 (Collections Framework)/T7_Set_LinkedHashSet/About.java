package T7_Set_LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

/*
  1. Ensure UniqueNess - each element appears only once.
  2. Preserving Order - the order in which items were added. 
     exact same sequence you added them—first added, first shown.
     both uniqueness and the original order of input.
     
2. How does LinkedHashSet maintain insertion order?
Answer:
Internally, LinkedHashSet maintains a --*doubly-linked list*-- along with the hash 
table. This linked list keeps track of the insertion sequence.
     
  
  Summary of Key Points
• LinkedHashSet ensures uniqueness like a HashSet but also keeps track of the 
  order in which elements were added.

• No Duplicate Elements: Maintains only unique elements, ensuring no repetitions.

• Insertion Order Maintained: Elements are stored and iterated in the same 
  order they were inserted.

• Efficient Operations: Average time complexity for basic operations is O(1).

• Use Cases: Ideal for maintaining a list of unique entries that also respects 
  the order they were added, like sign-up sheets, caches, and user preferences.
  
 Standard Definition:
A LinkedHashSet is a hash-based Set that remembers insertion order by linking 
its entries in a list. It gives you constant-time performance for basic 
operations, while guaranteeing no duplicates and preserving the order 
elements were added.

Simple explanation:
A LinkedHashSet is a special Java collection that behaves like a classroom 
roll book: it only lets you add each name once, and it always remembers the 
exact order in which you wrote them down. You can think of it as a hybrid 
between a HashSet (which prevents duplicates) and a List 
(which preserves order)—so you get the best of both worlds: no repeated entries 
and the original sign-up sequence intact.

Let's Understand the Key Characteristics:

* No Duplicate Elements: Like all sets, LinkedHashSet ensures that no 
  duplicates are present. Each element must be unique.
* Maintains Insertion Order: Unlike HashSet, LinkedHashSet maintains the 
  order in which elements were added. This means that if you iterate over a 
  LinkedHashSet, you'll get elements in the same order they were inserted.
* Efficient Performance: The performance of LinkedHashSet for adding, removing, 
  and checking elements is slightly slower than HashSet, but still very 
  efficient (average time complexity of O(1)) due to its hash table.
 
Ex.
1. Browser History (Web Browsers)
	When storing visited URLs in a session, you don't want to repeat entries if
    the user revisits the same page, but you do want to preserve the order.
	LinkedHashSet is perfect for maintaining a clean, non-repeating history list.

Analogy:
It's like bookmarking pages in a notebook — if you've already written one down, you skip it, but you still see all
bookmarks in the order they were added.

Common Interview Questions & Answers

1. What is a LinkedHashSet in Java?
Answer:
A LinkedHashSet is a hash-based Set implementation that maintains the insertion 
order of elements. It ensures no duplicates and returns elements in the order 
they were added.

2. How does LinkedHashSet maintain insertion order?
Answer:
Internally, LinkedHashSet maintains a doubly-linked list along with the hash 
table. This linked list keeps track of the insertion sequence.

3. How is LinkedHashSet different from HashSet?
Answer:
• Both avoid duplicates.
• HashSet does not preserve order.
• LinkedHashSet does preserve the order elements were inserted.

4. When would you use LinkedHashSet over TreeSet?
Answer:
When you care about insertion order but not natural sorting.
TreeSet sorts elements (which is slower), while LinkedHashSet just remembers the order of insertion (faster if sorting isn't needed).

Conclusion:
The LinkedHashSet in Java gives you the best of both worlds—maintaining unique 
elements and keeping them in the order they were added. Whether you're managing 
a user list, a visitor log, or a set of user preferences, LinkedHashSet makes 
sure nothing is duplicated while preserving a sense of order.
*/
public class About { // Operations
	public static void main(String[] args) {
		// Create a LinkedHashSet of strings
		Set<String> techTools = new LinkedHashSet<>();
		// Adding elements to the LinkedHashSet
		techTools.add("Java"); // Maintains Order ofInsertion
		techTools.add("Spring");
		techTools.add("Docker");
		techTools.add("Java"); // Duplicate element, will not be added
		
		// Display the elements (order is maintained)
		System.out.println("Tech Tools: " + techTools);
		
		// Removing an element
		techTools.remove("Spring");
		System.out.println("After removing Spring: " + techTools);
		
		// Checking if an element exists
		if (techTools.contains("Docker")) {
			System.out.println("Docker is in the tech tools set.");
		}
	}
}
