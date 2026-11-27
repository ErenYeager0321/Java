package T5_Generics;
/*
 * Generic Classes
A generic class is a class that can work with any data type. You define the type when you instantiate the class. It's like creating a locker at your college-depending on what you need to store, you can use the locker for books, sports equipment,
or lunch.

Example of a Generic Class:

// Generic class with a type parameter T
	class Box<T> { T is type which u want , it will be define we call the clas
	private T item;
	
	public void setItem(T item) {
	this.item = item;
	}
	
	public T getItem() {
	return item;
	}
	}

public class Main {
	public static void main(String[] args) {
	// Creating a Box for Strings
	Box<String> stringBox = new Box<>();
	stringBox.setItem("Textbook");
	System.out.println("String item: " + stringBox.getItem());
	
	// Creating a Box for Integers
	Box<Integer> intBox = new Box<>();
	intBox.setItem(101);
	System.out.println("Integer item: " + intBox.getItem());

	}
}

What's Happening Here?
1. Defining a Generic Class: We defined a generic class Box that can hold any type (T stands for type).
2. Specifying the Type: When creating a new Box, we specify the type (like String or Integer).
3. Type Safety: This ensures that the Box only holds the specified type, preventing accidental type mismatches.
 */
public class T1_GenericClass {

}
