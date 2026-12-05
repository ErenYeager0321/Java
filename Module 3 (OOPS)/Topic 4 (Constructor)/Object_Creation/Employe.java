package Object_Creation;

public class Employe {
	/*  Constructor - A Constructor is a Setter which has same NAME as CLASS and No Return Type(VOID)
	 *  It is called at the time of object creation not after creating the object*/
	private int id;
	private String Name;
	private int Salary;
	
	// SETTER --> Specialized Setter --> Constructor
	public Employe(int a ,  String b , int c) {
	    id = a;
		Name = b;
		Salary = c;
	}
	//GETTERS
	public int getid() {
			return id;
		}
	public String getName() {
		return Name;
	}
	public int getSalary() {
		return Salary;
	}
}
