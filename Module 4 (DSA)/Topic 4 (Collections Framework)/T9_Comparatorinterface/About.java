package T9_Comparatorinterface;

public class About {
/*
* By Using Comparator We Can Compare Multiple Objects At One Unlike Comparable
* toString is needed to print the Data.

Standard Definition:
The Comparator interface in Java is used to define custom ordering for objects.
Unlike Comparable, which defines a single natural order within the class, 
Comparator allows you to define multiple sorting strategies externally.
It contains one method:
int compare(T obj1, T obj2);

Simple Explanation:
Think of Comparator as a set of instructions you give Java to sort objects a 
specific way — like:
• "Sort by marks, lowest to highest"
• "Now sort the same list by name, A to Z"
Java will follow whatever rule you define — and you can define as many as you need.
 
 *How Does Comparator Work?
The Comparator interface is part of the java.util package, and it includes the compare() method:
public int compare(T obj1, T obj2);
The compare() method takes two objects and returns:
• A negative integer if obj1 should come before obj2
• Zero if they are considered equal
• A positive integer if obj1 should come after obj2

Implementing the Comparator Interface
Let's take a simple example to understand how Comparator works in a real-world scenario.
Let's say you have a class:

public class Student {
String name;
int marks;

public Student(String name, int marks) {
this.name = name;
this.marks = marks;
}

public String toString() {
return name + " " + marks;
}
}

Now create a list:
List<Student> students = new ArrayList<>();
students.add(new Student("Rahu", 85));
students.add(new Student("Riya", 75));
students.add(new Student("Priya", 75));
students.add(new Student("Ankit", 95));

Let's Start Sorting with Comparator:
Sort by Marks:

students.sort(new Comparator<Student>() {
public int compare(Student s1, Student s2) {
return Integer.compare(s1.marks, s2.marks);
}
});
System.out.println("Sorted by Marks: " + students);

Explanation:
Here, we're telling Java to compare students based on their marks.
The line: Integer.compare(s1.marks, s2.marks) checks the mark of the first student and compares it with the second.
• If s1.marks is less than s2.marks, it returns a negative number (so s1 comes before s2).
• If both are equal, it returns 0.
• If s1.marks is greater, it returns a positive number (so s1 comes after s2).
As a result, Java arranges the list in ascending order of marks.

Sort by Name:

	students.sort(new Comparator<Student>()) {
	public int compare(Student s1, Student s2) {
		return s1.name.compareTo(s2.name);
		}
	});
	System.out.println("Sorted by Name: " + students);

Explanation:
This time, we're comparing students based on their name.
The method s1.name.compareTo(s2.name) checks which name comes first alphabetically.
• It returns a negative number if s1.name should come before s2.name.
• Zero if both names are the same.
• A positive number if s1.name should come after s2.name.
This helps sort the list in A to Z order - just like how names are arranged in a contact list or attendance sheet.

Anonymous Classes and Lambdas for Comparator
Using anonymous classes is a common way to implement Comparator, but Java 8 introduced lambda expressions,
which make writing comparators more concise.
Here's the same example using lambda expressions:

	public static void main(String[] args) {
	List<Student> students = new ArrayList<>();
	students.add(new Student("Rahul", 85));
	students.add(new Student("Priya", 75));
	students.add(new Student("Ankit", 95));

// Sort by marks using lambda
	students.sort((s1, s2) -> Integer.compare(s1.marks, s2.marks));
	System.out.println("Sorted by marks: " + students);

// Sort by name using lambda
	students.sort((s1, s2) -> s1.name.compareTo(s2.name));
	System.out.println("Sorted by name: " + students);
	}

 */
}
