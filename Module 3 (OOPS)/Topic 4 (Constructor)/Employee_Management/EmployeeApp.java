package Employee_Management;

public class EmployeeApp {
	public static void main(String[] args) {
		Employee emp1 = new Employee("John Doe", 101, "HR");
		Employee emp2 = new Employee("Jane Smith", 102, "Finance");
		Employee emp3 = new Employee("Alice Johnson", 103, "IT");

		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
	}
}
