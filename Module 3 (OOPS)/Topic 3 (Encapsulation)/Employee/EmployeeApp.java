package Employee;

public class EmployeeApp {
	public static void main(String[] args) {
		Employe e = new Employe();
		e.setData(10, "Subaru", 25000);
		System.out.println("ID : " + e.getid() + " Name : " + e.getName() + " Salary : " + e.getSalary());
	}
}
