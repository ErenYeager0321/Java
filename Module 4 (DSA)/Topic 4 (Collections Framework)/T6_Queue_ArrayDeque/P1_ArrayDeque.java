package T6_Queue_ArrayDeque;
import java.util.*;
/*
Task:
Create a program that manages a dynamic queue of integers representing customer
IDs using Java Generics with ArrayDeque. Your program should:
1. Read an integer n representing the number of initial customers in the queue.
2. Read n integers from the user, representing customer IDs.
3. Read an integer representing a customer ID to add at the front of the queue.
4. Read another integer representing a customer ID to add at the end of the
queue.
5. Remove the customer at the front of the queue.
6. Print the updated queue of customer IDs.
 */

public class P1_ArrayDeque {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//1
		System.out.println("Enter Total Customers");
		int n =sc.nextInt();
		ArrayDeque<Integer> ad = new ArrayDeque<Integer>(n);
		//2
		System.out.println("Enter Queue Elements");
		for (int i = 0; i < n; i++) {
			ad.add(sc.nextInt());
		}
		//3
		System.out.println("Enter First Element");
		ad.addFirst(sc.nextInt());
		System.out.println("Enter Last Element");
		ad.addLast(sc.nextInt());
		System.out.println(ad);
		//4
		System.out.println("Removed First Element :"+ad.pollFirst());

		System.out.println("Updated Queue :"+ad);// Instead Of Using For Loop Simply Use This
//		System.out.print("[");
//		for (Integer i : ad) {
//			System.out.print(i+" ");
//		}
		System.out.println("]");
		sc.close();
	}
}
