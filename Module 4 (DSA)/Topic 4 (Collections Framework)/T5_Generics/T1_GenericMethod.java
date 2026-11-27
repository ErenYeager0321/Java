package T5_Generics;
/*
 Generic Methods
A generic method is a method that can operate on objects of various types. Just like you have one teacher who can teach multiple subjects, a generic method can work with different types of objects.
Example of a Generic Method:

public class Main {
	// Generic method with a type parameter T
	public static <T> void displayitem(T item) {
		System.out.println("item: " + item);
	}
	
	public static void main(String[] args) {
		// Calling the generic method with different types
		displayitem("Notebook");
		displayitem(123);
		displayitem(45.67);
	}
}
What's Happening Here?
1. Defining a Generic Method: The method displayitem() is a generic method that can accept any type ( T ).
2. Flexible Usage: We called it with different types like String, Integer, and Double.
3. Type Safety: This method is flexible enough to work with any data type while keeping type safety intact.
 */
public class T1_GenericMethod {

}
