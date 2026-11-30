package U12_WeakHashMap;

import java.util.WeakHashMap;

/*
 *WeakHashMap Is A Map Which will Store The Key Object if and Only if it is 
  used else wherein the program , if nowhere used in the program then 
  automatically key object will be removed .
  Ex.-1. You want to store temporary data, like a list of trending 
  restaurants — and automatically remove it when it's no longer needed.
 
 * Key And Value will be Deleted If they are not in use For a time And Not 
   being used anywherre except Map , So Garbage Collector Will Remove That 
   Key And Value .
    
What is WeakHashMap?
WeakHashMap is a map that holds its keys weakly. That means if a key is no 
longer used anywhere else in the program, Java's garbage collector can remove 
that key and its value from the map — all by itself.

Key Characteristics
WeakHashMap
1. Automatic Cleanup: Removes entries if keys are no longer used, making it efficient for caching.
2. No Strong References: Keys can be garbage collected since WeakHashMap doesn't hold strong references.
3. Not Thread-Safe: Needs synchronization for use in multi-threaded environments.
Code Example: Swiggy's Trending Cache 

public class WeakHashMapExample {
	public static void main(String[] args) {
	Map<Object, String> restaurantCache = new WeakHashMap<>();
	Object key1 = new Object();
	restaurantCache.put(key1, "The Spicy Grill - Trending Today");
	
	System.out.println("Before GC: " + restaurantCache);
	key1 = null; // Remove strong reference to key1
	System.gc(); // Request garbage collection
	
	// Pause to let garbage collection work
	try { Thread.sleep(1000); } 
	catch (InterruptedException e) { e.printStackTrace(); }
	
	System.out.println("After GC: " + restaurantCache);
	}
}
 
 */
public class T1_WeakHashMap {
	public static void main(String[] args) {
		String s1 = new String("A");
		String s2 = new String("B");
		String s3 = new String("C");
		String s4 = new String("D");

		WeakHashMap<String, Integer> whm = new WeakHashMap<String, Integer>();
		whm.put(s1, 100);
		whm.put(s2, 200);
		whm.put(s3, 300);
		whm.put(s4, 400);
		whm.put(new String("Z"), 999);// Z String Is Stored Only In thr Map And NOwhere Else In The Program
		System.out.println(whm);
		
		System.gc();
		for (int i = 0; i <= 500; i++) {
			System.out.print(" ");
		}
		System.out.println();
		System.out.println(whm);// After Not Being Used For A Long Time GC Removed the New String
	}
}
