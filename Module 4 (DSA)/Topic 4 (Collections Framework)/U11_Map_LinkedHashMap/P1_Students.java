package U11_Map_LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class P1_Students {
	public static void main(String[] args) {
		// TODO: Create a LinkedHashMap to store student records
		// TODO: Add students based on input
		// TODO: Retrieve a student's name using their roll number
		// TODO: Remove a student from the records
		// TODO: Print all student records in the order of arrival
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. Of Students");
		int n = sc.nextInt();
		
		LinkedHashMap<Integer, String> lhm = new LinkedHashMap<Integer, String>();
		for (int i = 0; i < n; i++) {
			System.out.println("Enter Studnet "+i+" Roll No. And Name");
			int roll = sc.nextInt();
			String Name = sc.next();
			lhm.put(roll, Name);
			System.out.println("Added Student --> "+roll+" "+Name);
		}
		
		System.out.println("Enter Student Roll No. To Get Name");
		int k = sc.nextInt();
		
		if(lhm.containsKey(k)) {
			System.out.println("Student Name - "+lhm.get(k));
		}else {
			System.out.println("Student Doesnt Exist");
		}
		
		System.out.println("Enter Student Roll No. To Remove");
		int v = sc.nextInt();
		
		if(lhm.containsKey(v)) {
			System.out.println("Student Removed - "+lhm.remove(v));
		}else {
			System.out.println("Student Doesnt Exist");
		}
		
		System.out.println(lhm);
		for (java.util.Map.Entry<Integer, String> entry : lhm.entrySet()) {
			System.out.println("Roll: " + entry.getKey() + ", Name: " + entry.getValue());
		}
		sc.close();
	}
}
