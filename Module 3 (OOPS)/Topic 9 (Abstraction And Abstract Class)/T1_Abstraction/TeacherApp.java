package T1_Abstraction;
/*
	Abstract - Means not Having the clarity of something , it always hides something ,  something which is abstract will not exist in the real world
	Ex. -  plane is flying but dont know it will fly high low , fast or slow
	
	Abstract Method -  A method that does not have implementation or body that has
	only declaration is called abstract method.
	
	Abstract Class  -  A class that is declared using abstract keyword that contains
	abstract methods or at least one abstract method becomes abstract class.
	* We Can create the reference of the Abstract Class but cannt create the *Object

Standard Definition:
Abstraction in Java is the concept of hiding the internal details of a system and showing only the essential features. It allows you to simplify complex systems by focusing only on what is important, without worrying about how things work behind the scenes.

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
abstract class Teacher {
	abstract void markAttendance();// with abstract we cant do implementation of method , without body and these can be override too
//	{
//		System.out.println("Teacher is marking Atendance");
//	}
	abstract void teach();
//	{
//		System.out.println("Teacher is Teaching");
//	}
}

class PhyT extends Teacher{
	String name;
	public PhyT(String name) {
		super();
		this.name = name;
	}
	void markAttendance() {
		System.out.println(name+"PhyTeacher is marking Atendance");
	}
	void teach() {
		System.out.println(name+"PhyTeacher is Teaching");
	}
}

class ChemT extends Teacher{
	String name;
	public ChemT(String name) {
		super();
		this.name = name;
	}
	void markAttendance() {
		System.out.println(name+"ChemTeacher is marking Atendance");
	}
	void teach() {
		System.out.println(name+"ChemTeacher is Teaching");
	}
}

class Kodnest {
	static void acceptTeacher(Teacher ref) {//acceptTeacher Is A Polymorphism
	ref.markAttendance();
	ref.teach();
	}
}

public class TeacherApp {
	public static void main(String[] args) {
		Kodnest.acceptTeacher(new PhyT("pt"));
		Kodnest.acceptTeacher(new ChemT("ct"));
	}
}
