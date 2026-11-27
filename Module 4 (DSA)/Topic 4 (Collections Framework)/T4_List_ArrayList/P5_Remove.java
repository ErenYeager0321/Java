package T4_List_ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class P5_Remove {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int n = sc.nextInt();
		ArrayList a = new ArrayList(n);
		
		System.out.println("Enter Array Value :");
		for (int i = 0; i < n; i++) {
			a.add(sc.nextInt());
		}
		System.out.println("Enter Index ");
		int m = sc.nextInt();
		System.out.println("Removed Value :"+a.remove(m));
		
		Iterator i = a.iterator();
		System.out.print("[");
		while(i.hasNext()) {
			System.out.print(i.next()+" ");
		}
		System.out.println("]");
		sc.close();	
		
		
	}
}
