package T7_Set_HashSet;

import java.util.HashSet;
/*
 * HashSet , Hashing Algorithm(whos responsibility is to generate hashcode by 
 * Making use of hash Fucntion)   
 * HashFucntion(which Generate Hash Code) , 
 * Hash Table(There are Buckets In which the data is Stored According to Its HashCode(HashCode Represents Bucket No.Or Position where Data Will Be Stored Inside Table))
  
  *If CollIson Happens automatically a linkedlist will be created contains both data of same hash code and its adddress will put in that hashcode place
  		Hashing Algorithm
	Hash Function (mod 10) Everyone will have diff funtion and Mod value , Here Hash Code Is According to Mod 10
* We Can Not Create HashFunction It will need a unique no. to avoid collison , for us collison will occur
100 - 1+0+0 → 1 mod 10 → 1 (Hash Code) Hash code is the table no. jaha wo placed hoge
25 - 2+5 → 7 mod 10 → 7 Collison Will Happen if 2 values get the same hash code
50 - 5+0 → 5 mod 10 → 5
75 - 7+5 → 12 → 1+2 → 3 mod 10 → 3
125 - 1+2+5 → 8 mod 10 → 8
150 - 1+5+0 → 6 mod 10 → 6
175 - 1+7+5 → 13 → 1+3 → 4 mod 10 → 4
And Also We Cannot Predict The Output Of HashSet
 */
public class T1_HashSet {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs. add (100);// Every Value will get a hashcode where they will be placed
		hs. add ( 25);
		hs. add (125);
		hs. add ( 75);
		hs. add ( 50);
		hs. add (150);
		hs. add (175);
		System.out.println(hs);
				
				
	}
}
