package U11_Map_LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Objects;


class Employee{
	int id;
	String Name;
	int Salary;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	
	public Employee(int id, String name, int salary) {
		super();
		this.id = id;
		Name = name;
		Salary = salary;
	}
	
	
	
	@Override
	public String toString() {
		return " Employee [id = " + id + ", Name = " + Name + ", Salary = " + Salary + "]";
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getSalary() {
		return Salary;
	}
	public void setSalary(int salary) {
		Salary = salary;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Name, Integer.valueOf(Salary), Integer.valueOf(id));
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
		return Objects.equals(Name, other.Name) && Salary == other.Salary && id == other.id;
	}
	
	
}

public class T1_LinkedHashMap {
	public static void main(String[] args) {
		LinkedHashMap<Integer, Employee> lhm = new LinkedHashMap<Integer, Employee>();
		lhm.put(10, new Employee(80 ,"Devesh", 99000));// Called Employee Constructor In Place Of Employee Value
		lhm.put(20, new Employee(90 ,"Avneesh", 89000));// Value Can Be Same But Key Cant Be Same
		lhm.put(30, new Employee(100 ,"Ayush", 79000));
		System.out.println(lhm);// Order Of Insertion
	
	
	
	}
}
