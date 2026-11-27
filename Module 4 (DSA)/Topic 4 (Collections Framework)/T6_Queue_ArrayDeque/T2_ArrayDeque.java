package T6_Queue_ArrayDeque;
import java.util.*;

public class T2_ArrayDeque {
	@SuppressWarnings({ "rawtypes", "unchecked", "unused" })
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		ArrayDeque<Integer> queue = new ArrayDeque();
		
		System.out.println("Enter Queue Elements");
		for (int i = 0; i < n; i++) {
			queue.add(sc.nextInt());
		}
//		queue.add(10);
//		queue.add(20);
//		queue.add(30);
//		queue.add(40);
//		queue.add(50);
		System.out.println(queue);
		
		for (int x : queue) { // for (Object x : queue) it will dont say error , int x : queue it will give error for this use generic
//			System.out.println(x);
			System.out.println(queue.poll());
		}
		System.out.println(queue);
		
//		System.out.println(queue.poll());
//		System.out.println(queue.poll());
//		System.out.println(queue.poll());
//		System.out.println(queue.poll());
//		System.out.println(queue.poll());
		
	sc.close();
	}
}
