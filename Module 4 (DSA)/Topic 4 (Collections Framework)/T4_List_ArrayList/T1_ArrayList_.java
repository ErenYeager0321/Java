package T4_List_ArrayList;

import java.util.ArrayList;
/*
 * ArrayList Is Also Called Dynamic Array , It is resizable and fixes all array disadvantages
   .Now We Can Add Any type of Data
   
    Standard Definition:
	ArrayList is a class in Java that implements the List interface. 
	It allows you to store a dynamic number of elements, meaning the 
	list grows or shrinks as items are added or removed.
	
	*Quick Takeaways (Use this for quick brushup)
	
* Why ArrayList: An ArrayList is like a flexible container that expands or shrinks as needed.
Unlike arrays, you don't have to guess its size beforehand. It grows or shrinks automatically,
saving you from running out of space or wasting memory.
* Main Benefits: You get easy resizing, ready-made methods for adding or removing items
(add()), remove()), and fast access (O(1)). Plus, it's type-safe, meaning fewer errors when
handling data.

* Key Things to Remember:
* add(): Easily adds items at the end of the list.
* get(index): Quickly gets an item at a specific position.
* remove(index): Removes items without much effort.
* Real-life Scenario: Imagine adding students to a classroom. Some come early, some come
late. ArrayLists ensure everyone gets a seat without manually rearranging the classroom.

* Common Pitfalls:
* Index Errors: Always check if your index is within range using size().
* Middle Insertion/Deletion: Inserting or deleting items in the middle takes time (O(n))
because other items need to move. It's better to add items at the end if possible!
* Tips for Interviews: Practice adding, removing, and getting items. Understand how resizing
works, and be ready to explain why ArrayLists are more flexible than arrays.
 */
public class T1_ArrayList_ {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
	ArrayList al = new ArrayList();
	al.add(10);// al.add(integer(10)) thats what compiler does, if we add Primmitve Data what will happen AUTOBOXING will Happen, it is Called *BOXING or *AUTOBOXING
	al.add(20);
	al.add(30);
	al.add(40);
	al.add("Subaru");
	al.add(3.147f);
	al.add(true);
	al.add('X');
	System.out.println(al);
	al.add(2, 99);// print 99 at index 2 and jo 2 me pehle se the wo right me shift ho jayega mtlb String ki size badh jayegi , agar Replace Karna hai to Set use krna pdega
	System.out.println(al);
	System.out.println(al.contains(99));
	System.out.println(al.get(2));// give the value of particular index
	System.out.println(al.indexOf(99));
	System.out.println(al.isEmpty());
	System.out.println(al.getFirst());
	System.out.println(al.getLast());
	System.out.println(al.remove(1));// remove(index)
	System.out.println("Size : "+al.size());// give the size of array
	
	
	}
}
