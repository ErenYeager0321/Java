package T2_IS_A_RelationShip;

public class Student extends Human{
	int marks;
	public Student(int marks) {
		super("Shaula", 400);// Student name and age
		this.marks = marks;
	}
	//Agg
	Book ref1;
	Car ref2;
}
