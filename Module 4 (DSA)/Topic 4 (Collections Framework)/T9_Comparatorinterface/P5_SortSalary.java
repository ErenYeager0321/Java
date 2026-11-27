package T9_Comparatorinterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Employee1 {
	private String name;
	private double salary;
	
	// Constructor to initialize Employee1 object
	public Employee1(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	
	// Getters for the fields
	public String getName() {
		return name;
	}
	
	public double getSalary() {
		return salary;
	}
	
	// Override toString to print Employee1 details
	@Override
	public String toString() {
		return "Employee1{name='" + name + "', salary=" + salary + "}";
	}
}

// Implement the SalaryComparator using the Comparator interface
class SalaryComparator implements Comparator<Employee1> {
	@Override
	public int compare(Employee1 e1, Employee1 e2) {
	// Compare salaries in ascending order
	if (e1.getSalary() > e2.getSalary()) {
		return 1;
	}
	else if (e1.getSalary() < e2.getSalary()) { 
		return -1;
	}
	else return 0;
	}
}

public class P5_SortSalary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Create an ArrayList to store Employee1 objects
		// TODO: Read the number of employees
		// TODO: Add Employee1 objects to the ArrayList
		// TODO: Sort employees by salary using Comparator
		// TODO: Print the sorted list of employees
		int n = sc.nextInt();
		sc.nextLine();

		ArrayList<Employee1> al = new ArrayList<>();
		for(int i=0; i<n; i++) {
		String name = sc.next();
			double salary = sc.nextDouble();
			al.add(new Employee1(name, salary));
		}

		Collections.sort(al, new SalaryComparator());
		System.out.println("Employee1s sorted by salary:");
		for(Employee1 x: al) {
			System.out.println(x);
		}
		sc.close();
	}
}
