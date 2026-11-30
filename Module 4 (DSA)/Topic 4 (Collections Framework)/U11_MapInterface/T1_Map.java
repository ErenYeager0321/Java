package U11_MapInterface;
/*
 *			<<Map>>
AbstractMap			<<Sortedmap>>
HashMap				<<Navigablemap>>
LinkedHashMap		TreeMap

Standard Definition:
The Map interface in Java stores data as key-value pairs. Each key is unique 
and maps to one value, while values can be duplicated.

Simple Explanation:
A Map is like a list where each item has a label. You give it something like a 
room number or a student ID, and it gives you the information linked to it - 
like the student's name. It helps you find things quickly without searching 
through everything.

Why Use a Map?
* To store related data together: A Map is useful when you want to connect one thing to another, like a student's roll number to their name.
* No repeated keys: Each label (key) must be different, so you won't accidentally store two values under the same name.
* Quick access: You can find the value you're looking for just by using its key - no need to search through everything.

Key Features of a Map
* Each key is different: You can't use the same key more than once. If you do, the old value gets replaced with the new one.
* Values can repeat: Different keys can point to the same value - that's okay.
* Easy to find values: You can quickly get the value you need by using the key, without going through everything.

Types of Map in Java
In Java, the Map interface comes in different forms, each with its own behavior. 
Let's look at the three most commonly used types and where you'd use them.

1. HashMap - Fast and Unordered
* Order: Does not maintain any specific order
* Performance: Very fast for adding, removing, and searching
* Use it when: You just need to store and access data quickly, and the order 
  doesn't matter
* Example: Keeping track of room numbers and the students staying in them.

2. LinkedHashMap - Keeps Things in the Order You Added
* Order: Maintains the order in which you insert items
* Performance: Slightly slower than HashMap, but still efficient
* Use it when: You want to keep things organized in the same order they were added
* Example: Showing the order in which students checked into a library.

3. TreeMap - Automatically Sorted
* Order: Keeps keys sorted (by default in natural order or custom order)
* Performance: A bit slower than HashMap, but useful when sorting matters
* Use it when: You need your data sorted by key - like alphabetically or by ID
* Example: Displaying student names in alphabetical order on a results page.

When Should You Use Each Type of Map?
* HashMap - Need speed? Go with this one. It's quick and efficient when you 
  just want to store and fetch data - no need to worry about the order.

* LinkedHashMap - Want both speed and order? This one keeps your data in the 
  exact order you added it. Great for things like logs, check-ins, or history.
  
* TreeMap - Like things neat and sorted? TreeMap keeps your keys in order - 
  whether it's names A to Z or roll numbers from smallest to largest.
 */


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.TreeMap;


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

public class T1_Map {
	public static void main(String[] args) {
//		HashMap<K(key), V(Value)> hm = new HashMap<K, V>()
	
		HashMap<Integer, Employee> hm  = new HashMap<Integer, Employee>();
//		hm.put(Integer Key, Employee Value);  Used To Add Data , HashMap Dont Use Add unlike Collections
		hm.put(100, new Employee(80 ,"Devesh", 99000));// Called Employee Constructor In Place Of Employee Value
		hm.put(200, new Employee(90 ,"Avneesh", 89000));// Value Can Be Same But Key Cant Be Same
		hm.put(300, new Employee(100 ,"Ayush", 99000));
		System.out.println(hm);//{100(Key) = (Value)Employee [id = 80, Name = Devesh, Salary = 99000]} {Key-Value Pair
	
		// Cant Predict The Order
		HashMap<Integer, String> hm1  = new HashMap<Integer, String>();
		hm1.put(10, "Devesh");
		hm1.put(20, "Anuradha");
		hm1.put(30, "Rimjhim");
		System.out.println(hm1);//{20=Anuradha, 10=Devesh, 30=Rimjhim} HashMap Gives Random Order As HashSet
		
		//Provides Order Of Insertion
		LinkedHashMap<Integer, String> lhm = new LinkedHashMap<Integer, String>();
		lhm.put(40, "Devesh");// Called Employee Constructor In Place Of Employee Value
		lhm.put(20, "Avneesh");// Value Can Be Same But Key Cant Be Same
		lhm.put(10, "Ayush");
		System.out.println(lhm);// Order Of Insertion
		
		//Sorted Order
		TreeMap<Integer, String> tm = new TreeMap<Integer, String>();
		tm.put(40, "Devesh");// Called Employee Constructor In Place Of Employee Value
		tm.put(20, "Avneesh");// Value Can Be Same But Key Cant Be Same
		tm.put(10, "Ayush");
		System.out.println(tm);// Sorted Ascending Order
	
		// To View Only Keys
//		Set<Integer> keys =  tm.keySet();
//		System.out.println(keys);
/*		Iterator<Integer> itr=keys.iterator(); Can Do That too
		while(itr.hasNext()) {
		System.out.print(itr.next()+ " ");
		} */
		System.out.println(tm.keySet());
		
		
		// To Print Only Vlaues
//		Set<String> values =  tm.values();
//		System.out.println(values);
/*		Collection<String> values=hm.values();
		Iterator<String> itr2=values.iterator();
		while(itr.hasNext()) {
		System.out.print(itr.next()+ " ");
		}		
 */
		System.out.println(tm.values());
	
		System.out.println(hm.containsKey(40));
	}
	
}



