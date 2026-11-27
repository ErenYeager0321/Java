package T8_HashCode_Equals;

import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;

class Person {
	@SuppressWarnings("unused")
	private String name;
	@SuppressWarnings("unused")
	private int age;

// TODO: Implement constructor, hashCode, and equals methods
	String model;
	int year;
	
	public Person(String model, int year) {
	super();
	this.model = model;
	this.year = year;
	}
	
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Person Person = (Person) obj;
		return year == Person.year && model.equals(Person.model);
	}
	
	public int hashCode() {
		return Objects.hash(model, year);
	}
	
	public String toString() {
		return "Person{name=" + model + ", age=" + year + "}";
	}
}

public class P3_Person {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of people (n)
		// TODO: Create a HashSet to store unique Person objects
		// TODO: Add Person objects to the HashSet and demonstrate correct behavior
		int n = sc.nextInt();
		sc.nextLine();
		HashSet<Car> set = new HashSet<>();
		for(int i=0; i<n; i++) {
			String model = sc.next();
			int year = sc.nextInt();
			Car c = new Car(model, year);
			set.add(c);
		}
		
		System.out.println("Unique people in the HashSet:");
		for (Car car : set) {
			System.out.println(car);
		}
		sc.close();
	}
}
