package T9_ComparabletInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Person1 implements Comparable<Person1> {
	private String name;
	private int age; 
	// TODO: Implement constructor, compareTo, and other necessary method
	public Person1(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	@Override
	public int compareTo(Person1 o) {
		// TODO Auto-generated method stub
		if(this.age>o.age) return 1;
		else if (this.age<o.age) return -1;
		else return 0;
	}
	
	public String toString() {
		return "Person{name='"+ name+"', age='"+age+"'}";
	}
}

public class P2_Person {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// TODO: Read the number of people (n)
		// TODO: Create an ArrayList to store Person objects

		// TODO: Add Person objects to the ArrayList
		// TODO: Sort the list of Person objects based on age using Collections.sort()
		int n = sc.nextInt();
		sc.nextLine();
		
		ArrayList<Person1> al = new ArrayList<>();
		for(int i=0; i<n; i++) {
			String name = sc.next();
			int age = sc.nextInt();
	
			al.add(new Person1(name, age));
		}

		Collections.sort(al);
		System.out.println("People sorted by age:");
		for(Person1 x:al) {
			System.out.println(x);
		}
		sc.close();
	}
}
