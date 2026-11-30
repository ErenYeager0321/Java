package U11_Map_HashMap;

import java.util.HashMap;
/*
 * HAshing Is Based On A Content Of the key 
 */
public class T2_Hashing {
	public static void main(String[] args) {
		String s1 = new String("A");// Hashing Alg Performs On Object Value if it is same it will only print 1
		String s2 = new String("A");
		String s3 = new String("A");
		String s4 = new String("A");

		HashMap<String, Integer> whm = new HashMap<String, Integer>();
		whm.put(s1, 1000);
		whm.put(s2, 2000);
		whm.put(s3, 3000);
		whm.put(s4, 4000);
		System.out.println(whm);
	}
}
