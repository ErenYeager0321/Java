package T4_List_ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
/*
 * What is the Iterable Interface?
Standard Definition:
The Iterable interface is a part of Java's core library, located in java.lang. 
It represents a collection that can be traversed, meaning you can visit each 
element one by one in sequence. The Iterable interface only contains a single 
abstract method: Iterator<T> iterator(): This method returns an Iterator object 
that provides the mechanism for iterating over elements in the collection.

Key Role: Once a class implements the Iterable interface, it can be used with 
a for-each loop, providing a more readable and cleaner way to access collection elements.

Why Do We Need Iterable?
You might be thinking, "Why do we need something like Iterable? Can't we just write 
a loop ourselves to go through a list or a set?" Yes, that's possible - but Iterable 
makes the process much easier and cleaner.
When a collection supports Iterable, it means you can use a special kind of 
loop - called the "for-each" loop - to go through every item, one by one. This 
saves you from writing extra code and makes your program easier to read and understand.

Why Use the Iterable Interface?
1. Easier Way to Loop Through Items
Iterable gives you a simple and neat way to go through all the items in a group, 
without worrying about how they're stored or organized inside.

2. Works with For-Each Loops
If a collection uses Iterable, you can use a for-each loop to access every item in it. 
This makes your code shorter and more readable.

3. Works with Your Own Custom Data Types
You can even make your own type of collection - like your own version of a 
list - and use Iterable to allow others (or yourself) to loop through it easily.
Let's Understand with an Example:

import java.util.ArrayList;
import java.util.Iterator;

public class Main {
	public static void main(String[] args) {
	ArrayList<String> animals = new ArrayList<>();
	animals.add("Cat");
	animals.add("Dog");
	animals.add("Cow");
	
	// The enhanced for-loop works because ArrayList implements Iterable
	for (String animal : animals) {
	System.out.println(animal);
	}
		// Output: Cat, Dog, Cow
	}
}
 */
public class T2_Iterator {
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(100);
		al.add(50);
		al.add(150);
		al.add(25);
		al.add(75);
		al.add(125);
		al.add(175);
		System.out.println(al);
		
		// Methods to print arraylist
		// 1st Using For Loop
		System.out.print("[");
		for (int i = 0; i < al.size(); i++) {
			System.out.print(al.get(i));
			if(i!=al.size()-1) {
				System.out.print(", ");
			}
		}
		System.out.println("]");
	
		// 2nd Enhanced For Loop
		System.out.print("[");
		int count = 0;
		for (Object o: al) {
			System.out.print(o);
			count++;
			if(count != al.size()) {
				System.out.print(", ");
			}
		}
		System.out.println("]");
	
		// 3rd Using Iterator ,  used to Traverse the Array
	/*  al------> 100 50 150 25 75 125 175
		    itr , itr starts from their thats why we use HasNext And Next       */
		Iterator itr = al.iterator(); // iterator always get placed before the 1st element of array
		System.out.print("[");
		count = 0;
		while(itr.hasNext()) {// hasNext will see if theres something in next or not
			System.out.print(itr.next());// next will return the value of next element and will go to next element
			count++;
			if(count != al.size())
				System.out.print(", ");
		}
		System.out.println("]");
	}
}
