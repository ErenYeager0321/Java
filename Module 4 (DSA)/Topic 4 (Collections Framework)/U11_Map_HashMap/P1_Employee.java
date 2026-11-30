package U11_Map_HashMap;

import java.util.HashMap;
import java.util.Scanner;

/*
 * Your Task:
Implement a program that performs the following operations using HashMap:
• Add Employee: Add a new employee with a unique ID and name.
• Retrieve Employee: Retrieve an employee's name using their ID.
• Remove Employee: Remove an employee from the system using their ID.
• Print All Employees: Print the entire list of employee records.

Input Format:
1. First Line: An integer n indicating the number of initial employees.
2. Next n Lines: Each line contains an integer Employee ID followed by a name (space-separated).
3. Next Line: An integer representing the Employee ID to retrieve the name.
4. Next Line: An integer representing the Employee ID to remove from the system.

Constraints:
• 0 ≤ n ≤ 100
• Each Employee ID is a positive integer between 1 and 10^6.
• Each Employee Name is a string of length between 1 and 100 containing uppercase and lowercase English letters.
• Employee names are case-sensitive ("Alice" and "alice" are different).
Sample Input:
3
101 Alice
102 Bob
103 Charlie
102
103
Sample Output:
Added: ID 101 -> Alice
Added: ID 102 -> Bob
Added: ID 103 -> Charlie
Employee Name: Bob
Employee removed: Charlie
ID: 101, Name: Alice
ID: 102, Name: Bob
 */


public class P1_Employee {
	public static void main(String[] args) {
		// TODO: Create a HashMap to store employee records
		// TODO: Read employee information and add them to the HashMap
		// TODO: Retrieve an employee's name using their ID
		// TODO: Remove an employee using their ID
		// TODO: Print all employee records
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter NO. Of Employees");
		int n = sc.nextInt();
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		for (int i = 0; i < n; i++) {
			System.out.println("Enter Employee "+i+" Id And Name ");
//			hm.put(sc.nextInt(), sc.next()); Can Do Like that For Less Space Complexity
//			System.out.println("After Input "+hm);
			int id = sc.nextInt();
			String name = sc.next();
			hm.put(id, name);
			System.out.println("Added: ID " + id + " -> " + name);
		}
		
		// TODO: Retrieve an employee's name using their ID
		System.out.println("Enter Employee key To get Info");
		int k = sc.nextInt();
		
		if(hm.containsKey(k)) {
			System.out.println("Employee Name - "+hm.get(k));
		}else {
			System.out.println("Employee Doesnt Exist");
		}
		
		// TODO: Remove an employee using their ID
		System.out.println("Enter Key To Remove Employee");
		int v = sc.nextInt();
		
		if(hm.containsKey(v)) {
			System.out.println("Employee Removed - "+hm.remove(v));
		}else {
			System.out.println("Employee Doesnt Exist");
		}
		
		for (HashMap.Entry<Integer, String> entry : hm.entrySet()) {
			System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
			}
		
		//Kodnest Way
//		Set<Integer> keys = hm.keySet();
//		Collection<String> values = hm.values();
//
//		int k = sc.nextInt();
//		int v = sc.nextInt();
//
//		if(keys.contains(k)) {
//			System.out.println("Employee Name: "+hm.get(k));
//		} else {
//			System.out.println("Employee not found.");
//		}
//
//		if(keys.contains(v)) {
//			System.out.println("Employee removed: "+hm.remove(v));
//		} else {
//			System.out.println("Employee not found.");
//		}
//		
//		for (HashMap.Entry<Integer, String> entry : hm.entrySet()) {
//			System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
//		}
		sc.close();
	}
}
