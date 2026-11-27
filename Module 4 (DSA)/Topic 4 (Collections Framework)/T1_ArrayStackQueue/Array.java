package T1_ArrayStackQueue;

class Array1{
	int arr[];

	public Array1(int size) {
		arr = new int[size];
	}
	
//	void insert(int index , int value) {
//		arr[index] = value;
//	}
	
	public void insert(int index,int value) {
		if(index<0 || index>arr.length-1)
		System.out.println("INDEX OUT OF BOUNDS");
		else
		arr[index]=value;
		}
	
	public void insertAll( int value) {
		for (int i = 0; i < arr.length; i++) {
			arr[i] = value;
		}
	}
	
//	void delete(int index ) {
//		arr[index] = 0;
//	}
	
	public void delete(int index) {
		if(index<0 || index>arr.length-1)
			System.out.println("INDEX OUT OF BOUNDS");
			else
			arr[index]= 0;
	}
	
	public boolean search(int key) {
		for (int i = 0; i < arr.length; i++) {
		if(arr[i]==key) {
			return true;
			}
		}
		return false;
	}
	
	public void display() {
		System.out.print("[ ");
		for (int i : arr) {
			System.out.print(i+" ");
			if(i!= arr.length) {
				System.out.print(",");
			}
		}
		System.out.println("]");
	}
	
}

public class Array {
	public static void main(String[] args) {
		Array1 arr = new Array1(5);
		arr.insert(2, 99);
		arr.display();
		arr.insertAll(20);
		arr.display();
		arr.delete(2);
		arr.display();
		System.out.println(arr.search(9));
	}
}
