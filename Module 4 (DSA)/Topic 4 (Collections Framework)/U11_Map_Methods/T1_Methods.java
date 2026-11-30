package U11_Map_Methods;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set; 
/*
 *MapViews - These 3 Are Called MapViews
 * keyset()
 * values()
 * entryset()
  Often Asked In Interviesws Explain Mapviews
 */
public class T1_Methods {
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(10, "Devesh");
		hm.put(20, "Arya");
		hm.put(30, "Sania");
		System.out.println(hm);
		
		// To Print Only Keys
//		Set<Integer> keys = hm.keySet();
/*		System.out.println(keys); // Can Directly Print or Use iterator
		Iterator<Integer> i = keys.iterator();
		while(i.hasNext()) {
			System.out.print(i.next());
		} */
		System.out.println(hm.keySet());
		
		// To Print Only Values
//		Set<String> values =  tm.values();
//		System.out.println(values); // Can Directly Print or Use iterator
/*		Collection<String> values=hm.values();
		Iterator<String> itr2=values.iterator();
		while(itr.hasNext()) {
		System.out.print(itr.next()+ " ");
		}		
 */
		System.out.println(hm.values());
		
		// Prints the whole set
		Set keyvalue = hm.entrySet();
		Iterator itr =keyvalue.iterator();
		while(itr.hasNext()) {
			System.out.print(itr.next()+ " ");
		}
//		System.out.println(keyvalue);
	}
}
