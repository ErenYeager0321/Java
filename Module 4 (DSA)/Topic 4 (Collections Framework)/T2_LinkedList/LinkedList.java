package T2_LinkedList;

class Node{
	int data;
	Node link;
	private Node first;

public void insertrear(int value) {
	// First Create A Node
	Node ref =new Node();
	ref.data = value;
	ref.link = null;
	
	// 2 Conditions Check if LL exist or not
	// If LL Doesnt Exist
	if(first==null) {
		first = ref;// Creating The First Node 
	}
	else {// If Exist
		//Traverse to the end
		Node temp = first;
		while(temp.link!=null) {// temp.link means current node Link Part(which contains add/link ofn next node)
			temp = temp.link;/*temp.link mtlb jis node me hai usme next node ka add hai wo le kr 
			next node me jayega , jab tak current node me next node ka add null na mil jaye, fir
			temp end node me pahuch jayega then uss null link me next node ka add de denge */
		}
		// attaching the new node to the last
		temp.link = ref;// ref is new node temp.link is add of that new node
	}
}

public void insertfront(int value) {
	// First Create A Node
		Node ref =new Node();
		ref.data = value;
		ref.link = null;
			
		// If LL Doesnt Exist
		if(first == null) {
			first=ref;
		}// if LL Exist
		else {
			ref.link = first; // new node will refer to the first node
			first = ref;
		}
}

public void deleterear() {
	// Check If LL Exist Or not
	// if Doesnt Exist
	if(first == null) {
		System.out.println("Deletion Not Possible as List is Empty");
	}
	// if exist we will traverse to the 1 node before the one we want to delete
	else {
		Node temp = first;
		while(temp.link.link != null) {
			temp  = temp.link; // now we at the 1 node before last node 
		}
		System.out.println("Element Deleted Is :"+(temp.link.data));
		temp.link = null;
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
		first = first.link;
	}
}

public void display() {
	if(first == null) {
		System.out.println("Display Not Possible as List is Empty");
	}
	else {
		Node temp = first;;
		while(temp!= null) {
			System.out.print(temp.data+" -> ");
			temp = temp.link;
		}
		System.out.println("");
	  }
   }
}


public class LinkedList {
	public static void main(String[] args) {
		Node n = new Node();
		n.insertrear(100);
		n.insertrear(200);
		n.insertrear(300);
		n.display();
		n.deletefront();
		n.display();
		n.insertfront(99);
		n.display();
		n.deleterear();
		n.display();
		
		
		
	}
}
