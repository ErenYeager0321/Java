package T1_ArrayStackQueue;


class Stack1{
	int arr[];
	int top = -1;
	public Stack1(int size) {
		arr = new int[size];
	}
	
	public void add(int value) {//Push
		if(top == arr.length-1) { // Or top! == arr.length-1 , on this u can push
			System.out.println("Stack Overflow");
		}
		else {
			top++;
			System.out.println("Inserted Value : "+(arr[top] = value));
//			 arr[top] = value;
		}
	}
	
	public void remove() {//Pop
		if(top == -1) {
			System.out.println("Stack UnderFlow/Empty");
		}
		else {
			System.out.println("Element Removed is :"+arr[top]);
//			arr[top] = 0;
			top--;
		}
	}
	
	  public void display() {
		  if(top==-1) {
			  System.out.println("Stack Is Empty");
		  } else {
		  
	        System.out.print("[ ");
	        for (int i = 0; i <= top; i++) {
	            System.out.print(arr[i] + " ");
	            if(i!=arr.length) {
	            	System.out.print(",");
	            }
	        }
	        System.out.println("]");
		  }
	   }
}

public class Stack {
	public static void main(String[] args) {
		Stack1 s = new Stack1(3);
		s.add(10);
		s.add(20);
		s.add(30);
		
		s.remove();
		s.remove();
		
		s.display();
		
	}
}
