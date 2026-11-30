package U13_ConcurrentCollection;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/*
 *Standard definition:
A concurrent collection is a special type of data structure in Java that's 
built for multi-tasking. It lets different parts of your program safely use 
the same data at the same time — whether it's adding, removing, or updating.
In simple words: it's like a shared notebook that many people can use — and 
it stays clean, neat, and up-to-date, no matter how busy things get.

Why Do We Need Them?
Without concurrent collections, managing shared data is like shouting across 
a noisy kitchen — orders get lost, overwritten, or mixed up.

With concurrent collections:
* Everyone (threads) can work at the same time
* The data stays clean and correct
* Your app keeps running smoothly even under pressure
 
 */
public class T1_ConColllection {
	public static void main(String[] args) {
	/*	ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(100);
		al.add(25);
		al.add(50);
		al.add(75);  */
		
		CopyOnWriteArrayList<Integer> al = new CopyOnWriteArrayList<Integer>();
		al.add(100);
		al.add(25);
		al.add(50);
		al.add(75);
		
		Iterator<Integer> i = al.iterator();// Iterator will only detect the problem and will Stop 
		while(i.hasNext()) {
			System.out.println(i.next());// Now Bcz Of CopyOnWrite A Copy Of List will Be Created On Which Iterator Will Run And On Other One Values will get added  
			al.add(200);/*Output Of Iterator 100 25 50 75 */ 
		}
		System.out.println(al);//Output [100, 25, 50, 75, 200, 200, 200, 200]
		
/*		for (int i = 0; i <= al.size()-1; i++) {
			System.out.println(al.get(i));// Reading the Data
			al.add(200);/* Adding While Reading The Data , Bcz Of this it will 
			 Stuck On Infinite Loop Bcz of size-1 and we are adding. For Not 
			 To Stuvk On Loop Use Iterator. 
		} */
		
/*		Iterator<Integer> i = al.iterator();// Iterator will only detect the problem and will Stop 
		while(i.hasNext()) {
			System.out.println(i.next());
			al.add(200);// it will give the error and will not stuck on the loop
		} 
*/
	}
}
