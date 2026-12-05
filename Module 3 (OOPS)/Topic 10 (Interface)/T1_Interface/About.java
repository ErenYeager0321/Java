package T1_Interface;
/*
IMP* What is the Diamond Problem?
Suppose both parent classes have a method named show().
If a child inherits from both, which parent's method should it use?
This creates ambiguity.
How does Interface solve this?
A class can implement multiple interfaces. But A Class Cant Extend Multiple Classes That Creates Diamond Shape Problem


*interface A {// An Interface Can Have Methods With implementation only When The Methods Are Default And Static
    default void show() {
        System.out.println("A");
    }
}
interface B {
    default void show() {
        System.out.println("B");
    }
}
class C implements A, B {
    public void show() {
        A.super.show();
        B.super.show();
    }
}
	
	What actually Interface is ?
	                          
	*So interface is used to achieve *pure abstraction, it is
	used to achieve *standardization and you cannot create
	the object of interface.
	
	*Types IMP 
    *An Interface which Contains Only 1 Abstract Method is Known As Functional Interface
	*Interface Contains Only Abstract Methods.
	*An Interface Which is empty is called Tagged / Marker /
	 Indicator interface .
	
	*Implements means giving the body to methods of an intetrface , if we 
	 wont give the body then these class methods will also behave like the 
	 abstract method and we wont be able to crate the object of these.
	 
	IMP Points To Remember
	*InterFace is basically a Abstract Class And Method , Speically used for 
	abstraction.
	
	*a interface can be implemented/extend by Classes , Also A classs can 
	 implement Multiple Interfaces.
	 
	* <<Demo>>//Interface
	void display();
	void sample();
	//Class	
	abstract Demo1  Here if a class implement(Partially Implement) only 1 method it will become Abstract
	void display(){}
	 
 * A Interface can not *Implement another interface bcz it can not have any body/definition.
 * A class cannot extend(Inheritance) an interface , it will always implement.
 * But A Interface  Can *Extend(Inherit) another Interface also Multiple Innterfaces too,  And class can also implement them.
	
 * A Class Can Extend Another Class And can Impllement an Interface too Like This 
   public class Sample3 extends Sample2 implements Sample1 , Extending must be perform first otherwise it will give error.
 * Interface Can Be USed to Achieve Multiple Inheritace.
	
	Standard definition:
	An Interface in Java programming language is defined as an abstract type used
	to specify the behaviour of a class. An interface in Java is a blueprint of a
	behaviour(method). A Java interface contains static constants and abstract
	methods.
	
	Simple Explanation:
	Imagine you're building smart home devices like lights, fans, and air conditioners. They
	all need to follow basic rules like turning on and turning off, but each device does it in
	its own way. A light might turn on with a button, an air conditioner with a remote, and a
	fan with a voice command. An interface helps by making all devices follow the same
	rules, but letting them decide how to do it.
	
	Why are Interfaces Important?
	• Flexibility: Interfaces allow each class to follow the same rules but implement them
	  in their own way.
	• Multiple Implementations: A class can follow multiple interfaces, giving it more
	  freedom.
	• No Restrictions: Unlike abstract classes, interfaces don't tell you how to do things;
	  they just tell you what to do.
	  
11. Difference between Interface and Abstract Class
This is a very common Java interview question.

Feature 			Interface 								Abstract class
Keyword 			interface 							abstract class
Methods 		Abstract, default, static, private 		Abstract and concrete
Variables 		public static final 					Instance and static variables
Constructor 	Not allowed 							Allowed
Object 			Cannot instantiate 						Cannot instantiate
Inheritance		Multiple interfaces 					One class
Implementation 		implements 							extends
Access modifiers 	Interface methods are generally   	Public, protected, private
        			public; private methods are allowed.
Purpose 		Define a contract 						Share common state and behaviour
	  
	  
*/
public class About {
/*
 * Interview Questions
1. What happens if an implementing class does not implement all methods?
There are two possibilities.
Case 1: Normal class
It must implement all inherited abstract methods.
Case 2: Abstract class
An abstract class can leave some abstract methods unimplemented.


2. Can an Interface have another Interface inside it?
Yes. It is called a nested interface.
Example:
interface Outer {
	interface Inner {
		void show();
	}
}
Implementation:
class Demo implements Outer.Inner {
	public void show() {
	System.out.println("Nested Interface");
	}
}


3. What is @FunctionalInterface?
It is an annotation that tells Java that the interface is intended to have exactly one abstract method.
If you declare two unrelated abstract methods, Java gives a compilation error.
@FunctionalInterface*
interface Demo {
	void show();
	void display(); // Error
}


4. Can we create an object of an Interface?
Directly, no.
</> Java
Animal a = new Animal(); // Error
But we can create an interface reference pointing to an object of an 
implementing class.

interface Animal {
    void eat();
}
class Dog implements Animal {
    public void eat() {
        System.out.println("Dog is eating");
    }
}    
    public static void main(String[] args) {
        Animal a = new Dog(); Interface Reference
        a.eat();
    }
    
 
5. Can an Interface have a constructor?
No.
An interface cannot have a constructor because it cannot be directly 
instantiated and has no instance state to initialize.


6. Can one interface extend multiple interfaces?
Yes!
interface A {
	void methodA();
}
interface B {
	void methodB();
}
interface C extends A, B {
	void methodC();
}



 */
}
