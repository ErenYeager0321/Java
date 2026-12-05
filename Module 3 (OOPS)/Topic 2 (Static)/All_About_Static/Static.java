package All_About_Static;

public class Static {
	public static void main(String[] args) {
/*	• Static variables are shared across all instances of a class and initialize when the class is loaded.
	• Static methods are tied to the class, not instances, and can be used without creating a class object, perfect for utility functions that don't need instance data.
	• Static blocks run once when the class is first loaded, setting up initial conditions before any instances or static methods are used.
	• Static variables are ideal for common data needed by all instances, like configuration settings or counters.
	• Static methods are great for tasks that require shared data but don't alter instance-specific details, such as calculations or accessing static variables.*/
/*	
	Q2. Can we override a static method?
	No. Static methods cannot be overridden. If a subclass declares a 
	static method with the same signature, it is called method hiding.
	
	Q3. Can a constructor be static?
	No. Constructors cannot be static because they are used to initialize 
	objects.
	
	Q4. Can we use this inside a static method?
	No. The this keyword refers to the current object, and a static method 
	doesn't belong to an object.
	
	Q5. Can we overload static methods?
	Yes. Static methods can be overloaded by changing their parameter list.
	
	Q6. Can we access static variables using an object?
	Yes, but it is not recommended. Prefer accessing them using the class 
	name.
	
1. Which variable is shared among all objects?
Instance variable
Static variable
Local variable
Final variable
Incorrect. Static variables have one shared copy per class.

2. Can a static method directly access a non-static variable?
   A non-static variable requires an object to access.
	
	*/
	}
}
