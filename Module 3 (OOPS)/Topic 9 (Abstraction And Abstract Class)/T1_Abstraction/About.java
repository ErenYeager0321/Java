package T1_Abstraction;
/*
Abstract - Means not Having the clarity of something , it always hides something , Something which is abstract will not exist in the real world
Ex. -  plane is flying but dont know it will fly high low , fast or slow.
IMP
*A class can only extend 1 abs class
*IT CAN HAVE CONSTRUCTOR , for super constructor chaining we need constructor
*Multiple inheritance isnt possible in abstract but possible in interface

Abstract Method -  A method that does not have implementation or body that has
only declaration is called abstract method. it never has any body.They Only can 
have body when these are inherited.

Abstract Class  -  A class that is declared using abstract keyword that contains
abstract methods or at least one abstract method becomes abstract class.
* We Can create the reference of the Abstract Class but cant create the *Object
* thats why we use Abstract to not make the object

Pure Abstraction -  A Abstract class which have only Abstract method Are Pure Abstraction.
Impure Abstraction - A Abstract Which Has Both Abstract And Concrete Method Or Only Concrete Method IsIMpure Abstraction.
					*If a A AbsClass Has Only Concrete Methods so it is created bcz we dont wanna make obj of it

Abstraction in Java
Abstraction is one of the four main pillars of OOPs. It means hiding 
implementation details and showing only essential information to the user.
In simple words, Abstraction focuses on what an object does rather than how it does it.

2. How to Achieve Abstraction in Java?
Java provides two ways to achieve abstraction:
1. Abstract Class
2. Interface

3. Abstract Class
An abstract class is a class declared using the abstract keyword.
It can contain:
* Abstract methods (methods without a body).
* Non-abstract methods (methods with a body).
* Constructors.
* Variables.

5. Abstract Class vs Interface
Abstract Class 								Interface
Declared using abstract class 			Declared using interface
Extended using extends 					Implemented using implements
Can have constructors 					Cannot have constructors
Can have instance variables 			Fields are public, static and final
Can have abstract and concrete methods  Can have abstract, default, static and private methods
A class can extend only one Absclass 		A class can implement multiple interfaces

Standard Definition:
Abstraction in Java is the concept of hiding the internal details of a system 
and showing only the essential features. It allows you to simplify complex 
systems by focusing only on what is important, without worrying about how 
things work behind the scenes.

Why is Abstraction Important?
1. Simplifies Complexity:
Abstraction helps you focus on important parts, hiding the complicated details. It's like using an app without needing to know how it works.
2. Hides Unnecessary Details:
Just like driving a car without knowing how the engine works, abstraction hides the complexity and shows only what's necessary.
3. Reusability:
It allows you to create general templates that can be used in different places, saving time and effort.
4. Easy Updates:
Abstraction makes it easy to update parts of the system without breaking other parts. It's like updating an app on your phone without affecting how you use it.

Real-World Applications of Abstraction
1. Smartphone Apps: Using apps like Instagram, you don't need to know how they work; you just enjoy posting or messaging.
2. Video Games: You play the game without worrying about how graphics or the game engine work.
3. Online Shopping: On Amazon, you select and buy items without thinking about payment processing or shipping.
4. School Software: Using Google Classroom, you check assignments without needing to know how the data is managed.
5. Social Media: You post or interact on Facebook without caring about how data is stored or how notifications work.
*/
public class About {

}
