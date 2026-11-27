package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class P5_Merging2Sets {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Set1");
        TreeSet<Integer> set1 = new TreeSet<>();
        System.out.println("Enter Number of Elements:");
        int n = sc.nextInt();

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
        	set1.add(sc.nextInt());
        }
        System.out.println("TreeSet: " + set1);
        
        System.out.println("Set2");
        TreeSet<Integer> set2 = new TreeSet<>();
        System.out.println("Enter Number of Elements:");
        int m = sc.nextInt();

        System.out.println("Enter Elements:");
        for (int i = 0; i < m; i++) {
        	set2.add(sc.nextInt());
        }
        set2.addAll(set1);
        System.out.println("TreeSet After Adding Set1 : " + set2);
        
        System.out.println("Set1 + Set2");
        TreeSet<Integer> set3 = new TreeSet<>();
        set3.addAll(set2);
        System.out.println(set3);
//        System.out.print("[");
//        for (Integer i : set3) {
//			System.out.print(i+" ");
//		}
//        System.out.println("]");
        sc.close();
	}
}
