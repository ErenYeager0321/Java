package T2_LinkedList;

class Node1{
	int data;
	Node1 prev; //prelink
	Node1 next;//postlink
	private Node1 first;
	
	public void insertrear(int value) {
		// First Create A Node
		Node1 ref =new Node1();
		ref.data = value;
		ref.prev = null;
		ref.next = null;
		
		// 2 Conditions Check if LL exist or not
		// If LL Doesnt Exist
		if(first==null) {
			first = ref;// Creating The First Node 
		}
		else {// If Exist
			//Traverse to the end
			Node1 temp = first;
			while(temp.next!=null) {
				temp = temp.next;
			}
			temp.next = ref; // Temp ke postlink me ref(newNode) ka add denge
			ref.prev = temp; // and ref ke prelink me temp ka add
		}
	}
	
	public void insertfront(int value) {
		// First Create A Node
			Node1 ref =new Node1();
			ref.data = value;
			ref.prev = null;
			ref.next = null;
				
			// If LL Doesnt Exist
			if(first == null) {
				first=ref;
			}// if LL Exist
			else {
				ref.next = first; // new node will refer to the first node
				first.prev = ref;
				first = ref;
			}
	}
	
	public void deleterear() {
		// Check If LL Exist Or not
		// if Doesnt Exist
		if(first == null) {
			System.out.println("Deletion Not Possible as List is Empty");
		}
//		 // If Only One Node Exists
//        else if (first.next == null) {
//            System.out.println("Element Deleted Is : " + first.data);
//            first = null;
//        }
		
		// if exist we will traverse to the 1 node before the one we want to delete
		else {
			Node1 temp = first;
			while(temp.next.next != null) {
				temp  = temp.next; 
			}
			System.out.println("Element Deleted Is :"+(temp.next.data));
			temp.next.prev = null;
			temp.next = null;
		}
	}
	
	public void deletefront() {
		// Check If LL Exist Or not
		// if Doesnt Exist
		if(first == null) {
			System.out.println("Deletion Not Possible as List is Empty");
		}
		// if exist we will traverse to the 1 node before the one we want to delete
		else {
			System.out.println("Element Deleted Is :"+first.data);
			first = first.next;
			first.prev = null;
		}
	}
	
	public void display() {
		if(first == null) {
			System.out.println("Display Not Possible as List is Empty");
		}
		else {
			Node1 temp = first;
			while(temp!= null) {
				System.out.print(temp.data+" -> ");
				temp = temp.next;
			}
			System.out.println("Null");
		  }
	   }
}

public class Doubly_LinkedList {
	public static void main(String[] args) {
		Node1 n = new  Node1();
		n.insertfront(100);
		n.insertrear(200);
		n.insertrear(300);
		n.display();
		n.deletefront();
		n.deleterear();
		n.display();
		
	}
}
