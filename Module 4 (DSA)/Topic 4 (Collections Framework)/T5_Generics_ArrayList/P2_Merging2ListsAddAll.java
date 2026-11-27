package T5_Generics_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class P2_Merging2ListsAddAll {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of colors for the first list (n1)
		// TODO: Create an ArrayList to store first list of colors
		// TODO: Read and add n1 colors to the first ArrayList
		// TODO: Read the number of colors for the second list (n2)
		// TODO: Create an ArrayList to store second list of colors
		// TODO: Read and add n2 colors to the second ArrayList
		// TODO: Merge both ArrayLists into a new ArrayList
		// TODO: Print all three lists as per the output format
		int n = sc.nextInt();
		ArrayList<String> al = new ArrayList<>(n);

		for(int i=0; i<n; i++) {
		al.add(sc.next());
		}

		int n1 = sc.nextInt();
		ArrayList<String> al1 = new ArrayList<>(n1);

		for(int i=0; i<n1; i++) {
		al1.add(sc.next());
		}

		System.out.print("List of first array: ");
		for(Object x:al) {
		System.out.print(x+ " ");
		}
		System.out.println();

		System.out.print("List of second array: ");
		for(Object x:al1) {
		System.out.print(x+ " ");
		}
		System.out.println();

		ArrayList<String> al2 = new ArrayList<>();
		al.addAll(al1);
		al2.addAll(al);

		System.out.print("New array: ");
		for(Object x:al2) {
		System.out.print(x+ " ");
		}
		sc.close();
		}
}
