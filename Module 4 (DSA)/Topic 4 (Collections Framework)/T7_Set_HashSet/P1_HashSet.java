package T7_Set_HashSet;

import java.util.HashSet;
import java.util.Scanner;
/*
Task:
Write a program that allows you to perform the following operations on a set of employee IDs:
1. ADD an employee ID.
2. REMOVE an employee ID.
3. CHECK whether an employee ID exists.
4. PRINT the current set of employee IDs.
The program will start by accepting a number of employee IDs and continue processing commands until the user inputs the command "STOP".

Input Format:
1. The first input is an integer n representing the number of employee IDs to add initially.
2. The next n inputs are the employee IDs (integers) to be added to the HashSet.
3. After that, the program accepts multiple commands:
• "ADD x": Adds the employee ID x to the set.
• "REMOVE x": Removes the employee ID x from the set if it exists.
• "CHECK x": Checks if the employee ID x exists in the set.
• "PRINT": Prints all employee IDs in the set.
• "STOP": Stops the program.

Output Format:
• After each "ADD" or "REMOVE", the program prints the updated set of employee IDs.
• For "CHECK", it prints "YES" if the employee ID exists, otherwise it prints "NO".
• For "PRINT", it prints all the employee IDs in the set, or "EMPTY" if the set is empty.
 */
public class P1_HashSet {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashSet hs =  new HashSet();
		System.out.println("Enter Size");
		int n =  sc.nextInt();
		
		System.out.println("Enter Employes ID");
		for (int i = 0; i < n; i++) {
			hs.add(sc.nextInt());
		
		}
		System.out.println("Enter Command or Commands");
		// Give Input Like This After For Loop , Add 40 Remove 102 Check 101 Print Stop
		while(true) {
			String command = sc.next();
			switch(command) {
			
			case "Add": // Add 40 Directly Add Lke this Or Input Add And then Add
				System.out.println("Value Is Added");
				hs.add(sc.nextInt());
				break;
				
			case "Remove":
				System.out.println("Value is Removed");
				hs.remove(sc.nextInt());
				break;
				
			case "Check":
//				System.out.println("Enter Value To Check");
				if(hs.contains(sc.nextInt())) {
					System.out.println("Yes It Contains");
				}else
					System.out.println("No It Doesnt Contains");
				break;
				
			case "Print":
				System.out.println(hs);
				break;
				
			case "Stop":
				System.out.println("Stopped");
				return;
			}sc.close();
		}
	}
}
