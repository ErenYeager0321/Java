package T3_Polymorphism;
/*GPT
 * What is Polymorphism in Java?
"Polymorphism means one name with multiple forms. It allows a method or object 
to behave differently depending on the situation. In Java, it is achieved 
through method overloading and method overriding."
Remember: Polymorphism = One thing, multiple forms. 
  
Interview Answer:
"Polymorphism is one of the four main pillars of OOPs. It means one thing having multiple forms. In Java, polymorphism allows us to perform a single task in different ways.
We achieve polymorphism using method overloading and method overriding."

Types of Polymorphism
There are two types:

1. Compile-Time Polymorphism (Static Polymorphism)
* Achieved through Method Overloading.
* Method name is the same, but parameters are different.
* The method call is resolved at compile time.
class Calculator {
	int add(int a, int b) {
	return a + b;
	}
	int add(int a, int b, int c) {
	return a + b + c;
	}	
}

2. Runtime Polymorphism (Dynamic Polymorphism)
• Achieved through Method Overriding.
• Parent and child classes have the same method signature.
• The method call is resolved at runtime based on the actual object.
• Requires Inheritance.
class Animal {
    void sound() {
        System.out.println("Animal Sound");
    }
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}
public class Main {
    public static void main(String[] args) {
        Animal a = new Dog();  // Upcasting , this will use everytime bcz without upcasting polymorphism not possible
        a.sound();
    }
}

*Difference Between Both
Compile-Time Runtime
Method Overloading Method Overriding
Static binding Dynamic binding
Decided at compile time Decided at runtime
Inheritance not required Inheritance required
 
 */
public class InterViewAns {
/* Mine
 * Interview Definition 
    It is one of the pillar of object orientation.
 	Polymorphism is a process where a single entity,
	entity like a variable or a method or an object
	taking multiple forms.
	Adv. - The advantage of polymorphism is flexibility and
	code compactness.
	
	There are two types of polymorphism, 
	compile time polymorphism, runtime polymorphism.
	
	*Compile time polymorphism is also called as virtual
	polymorphism or false polymorphism or static
	polymorphism.
	
	**To achieve compile time polymorphism we go for
	method overloading where in one class we will
	have multiple methods with the same name but
	difference in the signature.
 
 	*Next we have true polymorphism or runtime polymorphism 
 	or dynamic polymorphism, static, dynamic virtual true
	the compile time, runtime this opposite words.
	
	**Runtime polymorphism can be achieved using
	method overriding and and up casting inheritance.
	Can say Inheritanace too then explain overriding and casting
	
	Method Overriding - Method overriding is the process of inheriting the
	method from parent to child and changing the
	implementation according to the child's need.

	Casting - And up casting is the process of converting child
	type reference to parent type.
 */
}
