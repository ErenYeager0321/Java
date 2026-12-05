package T7_Super_Constructor_Chaining;


/* 
What is Implicit Super() Call in Java?
Implicit super() call means Java automatically calls the parent class's no-argument constructor when a
child class constructor is executed.

In simple words, whenever we create an object of a child class, Java automatically tries to execute the parent
class constructor first.
1. Example
class Parent {
	Parent() {
	System.out.println("Parent Constructor");
	}
}
class Child extends Parent {
	Child() {
	System.out.println("Child Constructor");
	}
}
public class Main {
	public static void main(String[] args) {
	Child obj = new Child();
	}
}
Output:
Parent Constructor
Child Constructor

2. Why does Parent Constructor execute first?
Because Java automatically inserts super() inside the child constructor.

So internally, Java treats this:
	class Child {
		Child() {
		System.out.println("Child Constructor");
		}
	}
	As this:
	class Child {
		Child() {
		super(); // Automatically inserted by Java
		System.out.println("Child Constructor");
		}
	}
Here, super() calls the parent class's no-argument constructor.
  
    About - 
	Standard Definition:
	In Java, implicit super() refers to the automatic call to the no-argument
	constructor of the parent class that the compiler inserts at the beginning of a
	subclass constructor if no super() or this() is explicitly written. This ensures that
	the parent class is properly initialized before the child class.
	
	Why Is It Important?
	• It keeps the object setup complete and correct
	• It avoids repeating code from the parent class
	• It helps you understand how things work in the background
	• It prepares the parent part of the object before the child part
*/


class Animal2 {
	// Constructor of Animal class
	public Animal2() {
	System.out.println("An animal is created.");
	}
}

class Dog extends Animal2 {
	// Constructor of Dog class
	public Dog() {
	// The compiler implicitly inserts super() here
	System.out.println("A dog is created.");
	}
}
	
public class T1_Implicit_SuperCall {
	public static void main(String[] args) {
		@SuppressWarnings("unused")
		Dog myDog = new Dog(); // Creating an instance of Dog
		}
}
