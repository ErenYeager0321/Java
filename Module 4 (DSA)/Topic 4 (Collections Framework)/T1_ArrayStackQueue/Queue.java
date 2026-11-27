package T1_ArrayStackQueue;

class Queue1{
	int queue[];
	int front = 0;
	int rear = -1;
	public Queue1(int size) {
		queue = new int[size];
	}
	
	public void push(int value) {//Push
		if(rear == queue.length-1) {
			System.out.println("Queue is Full");
		}
		else {
			rear++;
			System.out.println("Inserted Value : "+(queue[rear] = value));
//			 arr[rear] = value;
		}
	}
	
	public void remove() {//Pop
		if((front == -1 && rear == -1)||(front == queue.length)) {
			System.out.println("Queue Empty");
		}
		else {
			System.out.println("Element Removed is :"+queue[front]);
			front++;
//			arr[front] = 0;
		}
	}
	
	  public void display() {
		  if(front==-1 && rear == -1 ||(front == queue.length)) {
			  System.out.println("Queue Is Empty");
		  } else {
		  
	        System.out.print("[ ");
	        for (int i = front ; i <= rear; i++) {
	            System.out.print(queue[i] + " ");
	            if(i!=queue.length) {
	            	System.out.print(",");
	            }
	        }
	        System.out.println("]");
		  }
	   }
}

public class Queue {
	public static void main(String[] args) {
		Queue1 q = new Queue1(4);
		q.push(10);
		q.push(20);
		q.push(30);
		q.push(40);
		q.display();
		q.remove();
		q.remove();
		q.remove();
		q.remove();
		q.remove();
		q.display();
		q.push(50);
		q.display();
	/* Output
	Inserted Value : 10
	Inserted Value : 20
	Inserted Value : 30
	Inserted Value : 40
	[ 10 ,20 ,30 ,40 ,]
	Element Removed is :10
	Element Removed is :20
	Element Removed is :30
	Element Removed is :40
	Queue Empty
	Queue Is Empty
	Queue is Full , Thats the problem in Queue Once It utilize the queue(f at last) even the value is removed 
	Queue Is Empty  Front would be still at last so thats why it wont be able to add and Say Full, for this we use Circular Queue 
	 */
	
	}
}
