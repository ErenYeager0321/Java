package T7_Set_HashSet;

import java.util.HashSet;

/* Best Method For Searching , bcz it will see the hashcode and will directly search the bucket
 * HashSet , Hashing Algorithm(whos responsibility is to generate hashcode by 
 * Making use of hash Fucntion)   
 * HashFucntion(which Generate Hash Code) , 
 * Hash Table(There are Buckets In which the data is Stored According to 
   Its HashCode(HashCode Represents Bucket No.Or Position where Data Will Be Stored 
   Inside Table))
  
 *If CollIson Happens automatically a linkedlist will be created contains both data 
   of same hash code and its adddress will put in that hashcode place
  
 * Standard Definition
HashSet is a class in Java that implements the Set interface and is backed by 
a hash table. It stores values in no particular order and does not allow 
duplicates. HashSet is part of the java.util package.

In Simple Terms
HashSet is like a fast, automatic checklist.
Every time you try to add something:
 * Java checks if it's already on the list
 * If it's not there, it gets added
 * If it's already there, it's ignored - no errors, no duplicates
Unlike a list, HashSet doesn't care about the order of the items. It simply 
makes sure that each item is unique and can be found quickly when needed.

It's ideal when you want to store data that must not repeat, and you don't 
need to sort it.

Key Features of HashSet
Understanding the features of HashSet helps you decide when it's the right 
choice for your program. Here's what makes it unique:

1. No Duplicate Values
HashSet automatically avoids duplicates. If you try to add the same value again,
it will be ignored. This makes it a reliable choice for storing data where 
repetition isn't allowed, like usernames or email addresses.

2. No Guaranteed Order
Unlike lists or arrays, HashSet does not maintain the order in which items 
are added. The elements may appear in any order when you view them, and that 
order can change over time.

3. Fast Operations
Because HashSet is built on a hash table, it offers fast performance for 
common tasks like adding, removing, and checking if a value exists. This 
makes it efficient even when working with large amounts of data.

4. Supports One Null Value
HashSet allows a single null element. If you try to add more than one null, 
the additional ones will be ignored, just like duplicates.

 *How Does HashSet Work Internally?
HashSet uses a hashing mechanism to store items. Behind the scenes, it places each 
element into a "bucket" based on its hash code — a number generated from the item's 
value.

When you add an item:
• Java checks its hash code
• If the item doesn't already exist in that bucket, it's added
• If it does, the new item is ignored (because it's a duplicate)

This is what allows HashSet to provide quick performance, even with large amounts of data.

 *Common Operations with HashSet
	HashSet provides simple methods to manage your collection. Here's a breakdown of the most commonly used
	operations:
	
1. Adding Elements
Method: add(E element)
This method adds an item to the HashSet only if it is not already present. If the item already exists, the set remains
unchanged.(No Duplicates)
Example:
HashSet.add("Apple");

2. Removing Elements
Method: remove(Object o)
Removes a specific element from the set, if it exists. If the item is not found, nothing happens.
Example:
hashSet.remove("Apple");

3. Checking for Elements
Method: contains(Object o)
Checks whether a specific element is in the set. Returns true if it's found, otherwise false.
Example:
hashSet.contains("Apple"); // returns true or false

4. Iterating Through Elements
Method: Enhanced for loop or iterator()
Allows you to go through all the items in the HashSet. Note that the order is not guaranteed.
Example:
for (String item : hashSet) {
System.out.println(item);
}
 */
public class About {
	public static void main(String[] args) {
		// Create a HashSet of strings
		HashSet<String> techTools = new HashSet<>();

		// Adding elements to the HashSet
		techTools.add("Git");
		techTools.add("Docker");
		techTools.add("Kubernetes");
		techTools.add("Git"); // Duplicate element, will not be added

		// Display the elements (order may vary)
		System.out.println("Tech Tools: " + techTools);

		// Removing an element
		techTools.remove("Docker");
		System.out.println("After removing Docker: " + techTools);

		// Checking if an element exists
		if (techTools.contains("Kubernetes")) {
			System.out.println("Kubernetes is in the tech tools set.");
		}
	}
}
