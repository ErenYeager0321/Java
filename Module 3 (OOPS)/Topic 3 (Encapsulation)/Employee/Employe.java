package Employee;

public class Employe {
	private int id;
	private String Name;
	private int Salary;
	
	public void setData(int a ,  String b , int c) {
	    id = a;
		Name = b;
		Salary = c;
	}
	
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
