package T3_Polymorphism;
/*
* Interview Questions Based on This Program
Q1. Where is polymorphism happening in your program?
Polymorphism happens when the accept() method receives different child class 
objects using the parent class reference Teacher ref.

Q2. Why did you use Teacher as a parameter instead of PhyTeacher or ChemTeacher?
Because using the parent class reference allows us to accept objects of 
multiple child classes without creating separate methods for each child class.

Q3. Why did you use @Override?
To indicate that the child class is providing its own implementation of the 
parent class method. It also helps the compiler detect incorrect overriding.

Q4. Why did you make accept() static?
So that we can call the method directly using the College class name without 
creating its object. It is a convenience, not a requirement for polymorphism.

Q5. What happens if you don't override the teach() method in PhyTeacher?
The child class inherits the parent's teach() method, so the parent 
implementation executes.

 */
class Teacher{
	String name;
	public void markAttendance() {
		System.out.println("Teacher Is Marking Attendance");
	}
	
	public void teach() {
		System.out.println("Teacher Is Teaching ");
	}
}

class PhyTeacher extends Teacher{
	public PhyTeacher(String name) {
		this.name = name;
	}
	@Override
	public void markAttendance() {
		System.out.println(name+"PhyTeacher Is Marking Attendance");
	}
	@Override
	public void teach() {
		System.out.println(name+"PhyTeacher Is Teaching ");
	}
}

class ChemTeacher extends Teacher{
	public ChemTeacher(String name) {
		this.name = name;
	}
	
	public void markAttendance() {
		System.out.println(name+"ChemTeacher Is Marking Attendance");
	}
	
	public void teach() {
		System.out.println(name+"ChemTeacher Is Teaching ");
	}
}

/*class College
• public means accessible from other classes.
• static means we can call this method using the class name without creating a College object.
• accept() is the method name.
• Teacher ref is a parent class reference.
 */

class College {
/*Also Called Flexible Method
 *public void accept(Teacher ref) {//PolyMorphism is Teacher ref 1st Method */
	
	public static void accept(Teacher ref) {//PolyMorphism is Teacher ref , Making Static Because Gonna use this only for All Class
	ref.markAttendance();
	ref.teach();
	
/*Here is where Runtime Polymorphism happens.
  The method accepts a Teacher reference, but that reference can point to different child objects.
	 
2. Which concept allows the same method to behave differently for different teacher objects?
Encapsulation
Runtime Polymorphism
Constructor Overloading
Correct answer: Runtime Polymorphism

3. Is static responsible for achieving Runtime Polymorphism?
Yes
No
Correct answer: No 
*/
	}
}

public class TeacherApp {
	public static void main(String[] args) {
		//3rd(Main) Final Polymorphism , Static Method
		College.accept(new PhyTeacher("Emilia"));// Teacher Can Access All Teachers Class
		College.accept(new ChemTeacher("Rem"));
/*
In the first call:
* A Physics Teacher object is created.
* It is passed to accept().
* ref refers to a Physics Teacher object.
* Java executes the Physics Teacher's overridden methods.

In the second call:
* A Chemistry Teacher object is created.
* It is passed to accept().
* ref refers to a Chemistry Teacher object.
* Java executes the Chemistry Teacher's overridden methods. 
 */
		
/*  
	  * 2nd Without Static Method , It Has PolyM But Without Compactness And Flexibility
	    College c = new College();
		PhyTeacher Pt = new PhyTeacher("Emilia");
		c.accept(Pt);//PolyMorphism
		ChemTeacher Ct = new ChemTeacher("Rem");
		c.accept(Ct);//PolyMorphism
*/
		
		
/*		1st
  		Teacher ref;
		PhyTeacher Pt = new PhyTeacher("Emilia");
		ref = Pt;
		ref.markAttendance();
		ref.teach();
		 
		ChemTeacher Ct = new ChemTeacher("Rem");
		ref = Ct;
		ref.markAttendance();
		ref.teach();
	 	Here .MarkAttendance is having Plymorphism 1 to Many[1:M]
		*/
	}
}
