package T6_Queue_ArrayDeque;

import java.util.ArrayDeque;
import java.util.Scanner;

public class T2_ArrayDequeAs_Stack {
	@SuppressWarnings({ "rawtypes", "unchecked",  })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		ArrayDeque<Integer> stack = new ArrayDeque();
		System.out.println("Enter Queue Elements");
		for (int i = 0; i < n; i++) {
			stack.add(sc.nextInt());
		}
//		stack.add(10);
		System.out.println(stack);
		
		for (int i = 0; i < n; i++) {
		    System.out.println(stack.pollLast());
		}
		
		// Enhanced For Loop Will Give Error Use Normal Loop
//		for (int x : stack) { // for (Object x : queue) it will dont say error , int x : queue it will give error for this use generic
//			System.out.println(x);
//			System.out.println(stack.pollLast());// Poll will remove From Top , PollLast Will Remove From End 
//		}
		System.out.println(stack);
		sc.close();
	}
}
