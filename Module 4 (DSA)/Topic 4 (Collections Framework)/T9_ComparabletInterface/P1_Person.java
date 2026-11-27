package T9_ComparabletInterface;

import java.util.*;

public class P1_Person {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// Step 1: Create an ArrayList to store Person objects
		ArrayList<Person> people = new ArrayList<>();
		// Step 2: Read the number of people
		int n = sc.nextInt();
		sc.nextLine(); // Consume newline
		// Step 3: Add Person objects to the ArrayList
		for (int i = 0; i < n; i++) {
		String name = sc.next();
		int age = sc.nextInt();
		people.add(new Person(name, age));
		}
		// Step 4: Sort the list of Person objects based on age
		Collections.sort(people);
		// Step 5: Print the sorted list
		System.out.println("People sorted by age:");
		for (Person person : people) {
			System.out.println(person);
		}
		sc.close();
		}
}

//Step 6: Implement the Person class with Comparable interface
class Person implements Comparable<Person> {
	private String name;
	private int age;
	
	//Constructor
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	//Implement the compareTo method to compare persons by age
	@Override
	public int compareTo(Person other) {// Compare Ages
		if(this.age>other.age)
			return 1;
		else if(this.age<other.age)
			return -1;
		else return 0;
	}
	
	
	//Override toString for easy printing of Person objects
	@Override
	public String toString() {
		return "Person{name='" + name + "', age=" + age + "}";
	}
}