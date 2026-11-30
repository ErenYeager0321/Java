package U11_Map_HashMap;

import java.util.HashMap;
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

public class T1_HashMap {
	public static void main(String[] args) {
//		HashMap<K(key), V(Value)> hm = new HashMap<K, V>()
	
		HashMap<Integer, Employee> hm  = new HashMap<Integer, Employee>();
//		hm.put(Integer Key, Employee Value);  Used To Add Data , HashMap Dont Use Add unlike Collections
		hm.put(100, new Employee(80 ,"Devesh", 99000));// Called Employee Constructor In Place Of Employee Value
		hm.put(200, new Employee(90 ,"Avneesh", 89000));// Value Can Be Same But Key Cant Be Same
		hm.put(300, new Employee(100 ,"Ayush", 99000));
		System.out.println(hm);//{100(Key) = (Value)Employee [id = 80, Name = Devesh, Salary = 99000]} {Key-Value Pair
	
		HashMap<Integer, String> hm1  = new HashMap<Integer, String>();
		hm1.put(10, "Devesh");
		hm1.put(20, "Anuradha");
		hm1.put(30, "Rimjhim");
		System.out.println(hm1);//{20=Anuradha, 10=Devesh, 30=Rimjhim} HashMap Gives Random Order As HashSet
		
		
		
	}
	
}
