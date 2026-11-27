package T7_Set_TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

/*
 Kth Smallest Element means finding the element at position K when all 
 elements are arranged in ascending order (smallest to largest).
 
 Basically Particular Index ki Value Kyuki set Sort Rehta hai , isliye 
 jsko find krenge waha se end tak me wahi smallest hoga
 */
public class P4_KthSmallestElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        TreeSet<Integer> ts = new TreeSet<>();
        System.out.println("Enter Number of Elements:");
        int n = sc.nextInt();

        System.out.println("Enter Elements:");
        for (int i = 0; i < n; i++) {
            ts.add(sc.nextInt());
        }
        System.out.println("TreeSet: " + ts);
        
        System.out.println("Enter Index From which we wants to know Smallest Element");
        int k = sc.nextInt();
        
        if(k <= 0 || k >ts.size()) {
        	System.out.println("Invalid k Value");
        }
        else {
        	int count = 0;
        	for (Integer i : ts) {
				if(count == k) {
					System.out.println("From Index "+k+ " Smallest Element is : "+i);
					break;
				}
				else {
					count++;
					continue;
				}
			}
        }
        sc.close();
	}
}
