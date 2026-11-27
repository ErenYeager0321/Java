package T7_Set_TreeSet;

import java.util.Set;
import java.util.TreeSet;

/*
 *IMP- It Removes Duplicates In its Own 
 * it Sorts The Array 
 
 
Standard Definition
TreeSet is a class in Java that implements the Set interface and stores 
elements in sorted order, using a built-in system called a red-black tree.

Simple Explanation
Think of TreeSet like an alphabetically sorted guest list. When you add a new 
name:
• It checks if the name is already on the list
• If not, it adds it in the correct place
You don't have to sort or filter — TreeSet does it all on its own.

Key Characteristics of TreeSet
• No duplicates allowed — just like any Set, each item appears only once
• Sorted automatically — items are always kept in natural order (like A-Z or 1-100)
• No index-based access — you can't say "give me the second item"
• Works with Comparable values — like Strings, numbers, or anything that can be compared
 
1. Adding Elements
 * Method: add(E element)
 * Purpose: Adds an element while maintaining sorted order. If you add a duplicate, it simply won't be added.

2. Removing Elements
 * Method: remove(Object o)
 * Purpose: Removes an element from the set if it exists. The order is adjusted automatically.

3. Checking for Elements
 * Method: contains(Object o)
 * Purpose: Checks if a specific element is present, which is quick thanks to the balanced tree structure.

4. Retrieving First or Last Elements
 * Methods: first(), last()
 * Purpose: Retrieve the smallest or largest element, respectively, which is super efficient with TreeSet.

5. Iterating Through Elements
 * Method: Use an iterator or an enhanced for loop.
 * Purpose: Allows you to access elements in their sorted order.
 */
public class About { // Some Operations Of Set
	public static void main(String[] args) {
		// Create a TreeSet of strings
		Set<String> techStack = new TreeSet<>();

		// Adding elements to the TreeSet
		techStack.add("Java");
		techStack.add("Python");
		techStack.add("JavaScript");
		techStack.add("Java"); // Duplicate element, will not be added

		// Display the elements in sorted order
		System.out.println("Tech Stack: " + techStack);

		// Removing an element
		techStack.remove("JavaScript");
		System.out.println("After removing JavaScript: " + techStack);

		// Checking if an element exists
		if (techStack.contains("Python")) {
			System.out.println("Python is part of the tech stack.");
		}

		// Retrieve the first and last elements
		if (techStack instanceof TreeSet) {
			TreeSet<String> treeSet = (TreeSet<String>) techStack;
			System.out.println("First Element: " + treeSet.first());
			System.out.println("Last Element: " + treeSet.last());
		}
	}
}
