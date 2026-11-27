package T8_HashCode_Equals;
/*
 
 Key Points to Remember
* Java collections like HashSet use hashCode() to find items quickly.
* They use equals() to check whether two objects are actually the same.
* If two objects are equal, they must return the same hash code.
* When using custom classes in hash-based collections, always override both methods.
* Objects.hash() is a simple way to generate a proper hash code.
 
 Standard Definitions
• equals() is a method that checks if *two objects have the same *information 
		   inside them — like the same name and ID.
• hashCode() is a method that gives each object a number that helps Java 
		  quickly find and organize it in collections like HashSet or HashMap.

Simple Explanation
Think of storing student records in a digital cupboard.
• equals() is like comparing two student forms to see if they have the same 
           details — same name, same ID.
• hashCode() is like checking which drawer the form should be kept in.
Even if two forms have the same details, if they're placed in different drawers, the system won't realize they belong to the same
student. That's why both equals() and hashCode() must work together — so the system knows what to compare and where to look.

Why Are These Methods So Important?
Making Sure Items Are Not Repeated
In Java, tools like HashSet, HashMap, and LinkedHashSet are used to store items. But they need to know two things:
• Where to keep each item — this is decided by hashCode().
• Whether the item is already there — this is checked using equals().
If either of these methods is missing or not written correctly, Java might treat two identical items as different. This can lead to
duplicates or make the program unable to find an item that was already added. That's why both methods are important for keeping
your data clean and accurate.

The Problem Without Overriding
Imagine you're building a feature in the Kodnest app to store student profiles. If you don't override hashCode() and equals(), Java will use the default implementations provided by the Object class. This means that each object's hashCode() will be based on memory address, and equals() will simply check for reference equality.

Set<Student> set = new HashSet<>();
set.add(new Student("Ravi", 101));
set.add(new Student("Ravi", 101));
System.out.println(set.size()); // Output: 2

This set should store only unique students. But because we didn't override equals() and hashCode(), Java treats both students as different - even if their data is the same.
How to Override hashCode() and equals()
To make sure HashSet or LinkedHashSet can correctly determine the uniqueness of custom objects, you need to override both hashCode() and equals() methods.

import java.util.Objects;

public class Student {
	String name;
	int id;

	public Student(String name, int id) {
		this.name = name;
		this.id = id;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Student s = (Student) obj;
		return id == s.id && name.equals(s.name);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(name, id);
	}
}

Now when you add the same student twice:

Set<Student> set = new HashSet<>();
set.add(new Student("Ravi", 101));
set.add(new Student("Ravi", 101));
System.out.println(set.size()); // Output: 1
 */
public class About {

}
