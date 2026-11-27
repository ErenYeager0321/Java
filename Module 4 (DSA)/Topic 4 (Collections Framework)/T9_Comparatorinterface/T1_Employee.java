package T9_Comparatorinterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
/*
 *Comparables ComparteTO is used to Compare obly 1 thing
 *Comparators Compare let Compares Many things
 */
class Employee{
	int id;
	String name;
	int salary;
	
	public Employee() {

	}

	public Employee(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [ID = " + id + ", Name = " + name + ", Salary = " + salary + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
			Employee other = (Employee) obj;
			return id  ==  other.id;
	}
}
//Instead Of Making A Class We Can Directly Use Its Library
/*
 // Descending order comparator
	Comparator<Demo> descComparator = new Comparator<Demo>() {
	@Override
	public int compare(Demo o1, Demo o2) {
		return Integer.compare(o2.j, o1.j);
	}
};
 */
// Its The inside Implementation Of Comparator Util Library
class Comparator1 implements Comparator<Employee>{// Compares By Id
	@Override
	public int compare(Employee o1, Employee o2) {
		if(o1.id>o2.id)
			return 1;
		if(o1.id<o2.id)
			return -1;
		else 
			return 0;
	}
}
class Comparator2 implements Comparator<Employee>{// Compares By Name
	@Override
	public int compare(Employee o1, Employee o2) {
		return o1.name.compareTo(o2.name);
	}
}
class Comparator3 implements Comparator<Employee>{// Compares By Salary
	@Override
	public int compare(Employee o1, Employee o2) {
		if(o1.salary>o2.salary)
			return 1;
		if(o1.salary<o2.salary)
			return -1;
		else 
			return 0;
	}
}

public class T1_Employee {
	public static void main(String[] args) {
		Employee e1 = new Employee(10,"Devesh", 100000);
		Employee e2 = new Employee(20,"Devass", 90000);
		Employee e3 = new Employee(30,"Dev", 950000);
		
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(e1);
		al.add(e2);
		al.add(e3);
		
		System.out.println("Compares By Id");
		Collections.sort(al , new Comparator1());// Compares By Id
		System.out.println(al);
		System.out.println("");
		
		System.out.println("Compares By Name");
		Collections.sort(al , new Comparator2());// Compares By Name
		System.out.println(al);
		System.out.println("");
		
		System.out.println("Compares By Salary");
		Collections.sort(al , new Comparator3());// Compares By Salary
		System.out.println(al);
		System.out.println("");
		
////	Comparator1 c1 = new Comparator1(); Instead of here write with int result
//		int res1 = new Comparator1().compare(e1, e2);
//		if(res1>0) {
//		System.out.println(e1+" IS GREATER BASED ON ID");
//		}
//		else {
//		System.out.println(e2+" IS GRERATER BASED ON ID");
//		}
//		
////		Comparator2 c2 = new Comparator2();
//		int res2 = new Comparator2().compare(e1, e3);
//		if(res2>0) {
//			System.out.println(e1+" IS GREATER BASED ON NAME");
//		}
//		else {
//			System.out.println(e2+" IS GRERATER BASED ON NAME");
//		}
//		System.out.println(res2);
//		
////		Comparator3 c3 = new Comparator3();
//		int res3 = new Comparator3().compare(e2, e3);
//		if(res3>0) {
//			System.out.println(e1+" IS GREATER BASED ON SALARY");
//		}
//		else {
//			System.out.println(e2+" IS GRERATER BASED ON SALARY");
//		}
//		System.out.println(res3);
	}
}
