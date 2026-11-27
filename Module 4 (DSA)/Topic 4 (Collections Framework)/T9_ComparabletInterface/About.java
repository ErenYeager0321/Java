package T9_ComparabletInterface;
/*
 
 1. What is the Comparable interface and why is it used?
* Answer: The Comparable interface is used to define a natural ordering for 
  objects of a class. It allows you to compare objects, which is particularly 
  useful when sorting collections like List or Set. By implementing Comparable, 
  you specify how two instances of the class should be compared, which 
  simplifies sorting.
 *You might be asked to explain the purpose of the Comparable interface and how 
 it is used to define natural ordering.

2. How is compareTo() different from equals()?
* Answer: compareTo() is used for sorting objects and returns a value that 
 indicates whether the object is less than, equal to, or greater than another. 
 equals() is used to check if two objects are logically the same. While 
 compareTo() defines the order, equals() defines equality.

* Be prepared to explain the differences and how compareTo() is used for 
  sorting while equals() is used for checking equality.
 
 Key Takeaways
* The Comparable interface is used to define how objects should be sorted.
* It contains one method: compareTo(), which compares the current object with another.
* If you want your class to be sortable using Collections.sort(), you must implement Comparable.
* You can only define one natural order using Comparable (like by name or by score).
* For multiple sorting rules, use the Comparator interface.
 
Standard Definition:
The Comparable interface lets a class define how its objects should be compared 
with each other. It contains just
one method:
int compareTo(Object o)

Simple Explanation:
Imagine you're organizing a list of student names. You need a rule to decide 
who comes first. Should it be alphabetically?
By marks? By age?

class Book implements Comparable<Book> {
	String title;
	int year;

	Book(String title, int year) {
		this.title = title;
		this.year = year;
	}
	
	@Override
	public int compareTo(Book other) {
		return this.title.compareTo(other.title);
	}

Now when you run:
Collections.sort(books);
The books will be sorted by title in A-Z order.

What Does compareTo() Return?
The compareTo() method returns:

* A negative number if the current object comes before the other
* Zero if both are equal
* A positive number if the current object comes after the other
This result tells Java how to arrange the items.


 */
public class About {

}
