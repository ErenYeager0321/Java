package T5_Generics_ArrayList;

import java.util.ArrayList;

public class T1_ArrayList {
	public static void main(String[] args) {
		// ArrayList As Generic As String
		ArrayList<Integer> al = new ArrayList<Integer>();// It Will Only Store String Type Of Data
		al.add(10);
		al.add(20);
		al.add(30);
		System.out.println(al);
		
		// ArrayList As Generic As String
		ArrayList<Double> al2 = new ArrayList<Double>();// It Will Only Store String Type Of Data
//		al2.add(10); Error Only Double Allowed
//		al2.add(20);
		al2.add(3.0);
		System.out.println(al2);
		
		// ArrayList As Generic As String
		ArrayList<String> al1 = new ArrayList<String>();// It Will Only Store String Type Of Data
		al1.add("Hello");
		al1.add("World");
		al1.add("Fuck You All");
		System.out.println(al1);
	}
}
