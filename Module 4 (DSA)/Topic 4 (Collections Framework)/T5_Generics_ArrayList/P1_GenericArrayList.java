package T5_Generics_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

//Generic ArrayList Of All Types
public class P1_GenericArrayList {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Enter No. Of Elements ");
		int n = sc.nextInt(); // number of elements
		String type = sc.next(); // type name
		insert(n, type);
	}
	
	private static void insert(int n, String type) {
		if(type.equals("Integer")) {
			// Integer
			ArrayList<Integer> al = new ArrayList<Integer>(n);
			System.out.println("Enter Elements In Array");
			for (int i = 0; i < n; i++) {
				al.add(sc.nextInt());
			}
			
			System.out.println("Size: " + al.size());
			System.out.print("Elements: ");
			
			System.out.print("[");
			for(Object x: al) {
				System.out.print(x+" ");
			}
			System.out.println("]");
		}
		
		else if(type.equals("String")) {
			//String
			ArrayList<String> al = new ArrayList<String>(n);
			System.out.println("Enter Elements In Array");
			for (int i = 0; i < n; i++) {
				al.add(sc.next());
			}
			
			System.out.println("Size: " + al.size());
			System.out.print("Elements: ");
			
			System.out.print("[");
			for(Object x: al) {
				System.out.print(x+" ");
			}
			System.out.println("]");
			
		}
		else if(type.equals("Double")){
			
			ArrayList<Double> al = new ArrayList<Double>(n);
			System.out.println("Enter Elements In Array");
			for (int i = 0; i < n; i++) {
				al.add(sc.nextDouble());
			}
			
			System.out.println("Size: " + al.size());
			System.out.print("Elements: ");
			
			System.out.print("[");
			for(Object x: al) {
				System.out.print(x+" ");
			}
			System.out.println("]");
		}
		
	}
}
