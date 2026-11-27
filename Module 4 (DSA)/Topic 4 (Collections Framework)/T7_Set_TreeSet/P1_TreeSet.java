package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;


/*
 Implementation of TreeSet
You are managing a tech stack of programming languages used by a
company. Your task is to:

1. Add new programming languages to the tech stack, ensuring the list
   is always sorted alphabetically.
2. Remove languages from the stack.
3. Check if a specific language is present in the tech stack.
4. Print the first and last programming languages in alphabetical order.
5. Print the entire stack in sorted order.

Use a TreeSet to ensure no duplicates are added, and all operations
maintain alphabetical order.
 */
public class P1_TreeSet {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TreeSet<String> ts = new TreeSet<String>();// TechStack
		System.out.println("Enter Number Of Languages");
		int n = sc.nextInt();
		//1
	    System.out.println("Enter Programming Languages:");
		for (int i = 0; i < n; i++) {
			ts.add(sc.next());
		}
		
		// Display all languages
        System.out.println("Tech Stack: " + ts);// TreeSet Will Sort the Stack On Its Own
        
		//2 Remove 
        System.out.println("Enter Lang To Remove");
        ts.remove(sc.next());
        
        //3. Check if a specific language is present in the tech stack.
        System.out.println("Enter The Lang To Check If it is Present");
        String check = sc.next();
        if(ts.contains(check)) {
        	System.out.println("Language "+check+" is Present");
        }else {
        	System.out.println(check+" is Not Present");
        }
        
        //*4. Print the first and last programming languages in alphabetical order.
        System.out.println("First Lang : "+ts.first());
        System.out.println("Last Lang : "+ts.last());
        
        //5. Print the entire stack in sorted order.
        System.out.println(ts);
        sc.close();
	}
}
